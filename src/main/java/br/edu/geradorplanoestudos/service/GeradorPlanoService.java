package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.PlanoEstudoDTO;
import br.edu.geradorplanoestudos.model.dto.RecalculoResultadoDTO;
import br.edu.geradorplanoestudos.model.dto.SessaoSemAlocacaoDTO;
import br.edu.geradorplanoestudos.model.entity.*;
import br.edu.geradorplanoestudos.model.enums.StatusSessao;
import br.edu.geradorplanoestudos.model.enums.TipoSessao;
import br.edu.geradorplanoestudos.model.mapper.PlanoEstudoMapper;
import br.edu.geradorplanoestudos.repository.DisciplinaRepository;
import br.edu.geradorplanoestudos.repository.DisponibilidadeRepository;
import br.edu.geradorplanoestudos.repository.PlanoEstudoRepository;
import br.edu.geradorplanoestudos.repository.SessaoEstudoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@ApplicationScoped
public class GeradorPlanoService {

    @Inject
    PlanoEstudoRepository planoRepository;

    @Inject
    DisciplinaRepository disciplinaRepository;

    @Inject
    DisponibilidadeRepository disponibilidadeRepository;

    @Inject
    SessaoEstudoRepository sessaoEstudoRepository;

    @Inject
    LoginService loginService;

    @Inject
    PlanoEstudoMapper mapper;

    /**
     * Gera um novo Plano de Estudos através do Algoritmo Guloso (Greedy Approach) em Duas Etapas.
     * * O algoritmo organiza os tópicos sequencialmente através dos dias disponíveis.
     * Etapa 1: Agenda todas as sessões iniciais para evitar Starvation.
     * Etapa 2: Agenda sessões de revisão via Spaced Repetition dinâmico nas janelas livres.
     */
    @Transactional
    public PlanoEstudoDTO gerarPlano(String nome, LocalDate dataInicio, List<Long> disciplinasIds) {
        List<Disciplina> disciplinas = disciplinasIds.stream()
                .map(id -> disciplinaRepository.findById(id, getUsuarioLogadoId()))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        if (disciplinas.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma disciplina selecionada para o plano.");
        }

        List<Disponibilidade> disponibilidades = disponibilidadeRepository.findByUsuarioId(getUsuarioLogadoId());
        if (disponibilidades.isEmpty()) {
            throw new IllegalArgumentException("A disponibilidade de horários não foi configurada para o usuário.");
        }

        // Mapear capacidade por dia (Convertendo horas para minutos)
        Map<DayOfWeek, Integer> capacidadePorDia = disponibilidades.stream()
                .collect(Collectors.toMap(Disponibilidade::getDiaSemana, d -> (int) (d.getHorasDisponiveis() * 60)));

        PlanoEstudo plano = new PlanoEstudo(nome, dataInicio, getUsuarioLogado());
        plano.setDisciplinas(new ArrayList<>(disciplinas));

        Map<LocalDate, Integer> minutosOcupados = new HashMap<>();
        preencherHorariosComSessoesExistentes(minutosOcupados, getUsuarioLogadoId());

        // 1. Order disciplinas por Data de Prova (as provas mais próximas ganham prioridade)
        disciplinas.sort(Comparator.comparing(Disciplina::getDataProva));

        final int DURACAO_ESTUDO_MINUTOS = 60;
        final int DURACAO_REVISAO_MINUTOS = 30;

        // Classe auxiliar para o processamento em duas etapas
        class AgendamentoInicial {
            final Topico topico;
            final Disciplina disciplina;
            final LocalDate dataEstudo;

            AgendamentoInicial(Topico topico, Disciplina disciplina, LocalDate dataEstudo) {
                this.topico = topico;
                this.disciplina = disciplina;
                this.dataEstudo = dataEstudo;
            }
        }

        List<AgendamentoInicial> sessoesIniciaisAgendadas = new ArrayList<>();

        // --- ETAPA 1: Priorizar as Sessões Iniciais (Evita Starvation) ---
        for (Disciplina disciplina : disciplinas) {
            List<Topico> topicos = new ArrayList<>(disciplina.getTopicos());

            if (topicos.isEmpty()) continue;

            // Ordenar tópicos por sua ordem lógica de aprendizado
            topicos.sort(Comparator.comparing(Topico::getOrdem));
            LocalDate currentDate = dataInicio;

            for (Topico topico : topicos) {
                LocalDate diaEstudo = encontrarProximoDiaDisponivel(currentDate, disciplina.getDataProva(), DURACAO_ESTUDO_MINUTOS, capacidadePorDia, minutosOcupados);

                if (diaEstudo != null) {
                    SessaoEstudo inicial = new SessaoEstudo(diaEstudo, TipoSessao.INICIAL, DURACAO_ESTUDO_MINUTOS, topico, plano);
                    plano.addSessao(inicial);
                    alocarTempo(diaEstudo, DURACAO_ESTUDO_MINUTOS, minutosOcupados);

                    sessoesIniciaisAgendadas.add(new AgendamentoInicial(topico, disciplina, diaEstudo));
                    currentDate = diaEstudo;
                }
            }
        }

        // --- ETAPA 2: Agendar Revisões com Spaced Repetition Dinâmico ---
        int[] intervalosRevisao = {1, 6, 8, 15}; // Equivalente aos saltos para R1, R2, R3, R4
        TipoSessao[] tiposRevisao = {TipoSessao.REVISAO_1, TipoSessao.REVISAO_2, TipoSessao.REVISAO_3, TipoSessao.REVISAO_4};

        for (AgendamentoInicial agendamento : sessoesIniciaisAgendadas) {
            LocalDate dataBaseParaProximaRevisao = agendamento.dataEstudo;

            for (int i = 0; i < intervalosRevisao.length; i++) {
                LocalDate target = dataBaseParaProximaRevisao.plusDays(intervalosRevisao[i]);

                if (target.isAfter(agendamento.disciplina.getDataProva())) {
                    break;
                }

                LocalDate diaRevisao = encontrarProximoDiaDisponivel(target, agendamento.disciplina.getDataProva(), DURACAO_REVISAO_MINUTOS, capacidadePorDia, minutosOcupados);

                if (diaRevisao != null) {
                    SessaoEstudo revisao = new SessaoEstudo(diaRevisao, tiposRevisao[i], DURACAO_REVISAO_MINUTOS, agendamento.topico, plano);
                    plano.addSessao(revisao);
                    alocarTempo(diaRevisao, DURACAO_REVISAO_MINUTOS, minutosOcupados);

                    dataBaseParaProximaRevisao = diaRevisao;
                }
            }
        }

        planoRepository.persist(plano);
        return mapper.toDTO(plano);
    }

    /**
     * Recalcula o cronograma aplicando o Efeito Dominó.
     * Encontra a primeira sessão atrasada de cada tópico e reagenda ela e todas as subsequentes
     * daquele tópico, utilizando a abordagem de Duas Etapas para evitar Starvation.
     */
    @Transactional
    public RecalculoResultadoDTO recalcularPlano(Long planoId) {
        Long usuarioId = getUsuarioLogadoId();
        PlanoEstudo plano = planoRepository.findById(planoId, usuarioId);
        if (plano == null) {
            throw new IllegalArgumentException("Plano não encontrado ou não pertence ao usuário.");
        }

        List<Disponibilidade> disponibilidades = disponibilidadeRepository.findByUsuarioId(usuarioId);
        if (disponibilidades.isEmpty()) {
            throw new IllegalArgumentException("A disponibilidade de horários não foi configurada para o usuário.");
        }

        Map<DayOfWeek, Integer> capacidadePorDia = disponibilidades.stream()
                .collect(Collectors.toMap(Disponibilidade::getDiaSemana, d -> (int) (d.getHorasDisponiveis() * 60)));

        boolean possuiAtrasadas = plano.getSessoes().stream().anyMatch(s -> s.getStatus() == StatusSessao.ATRASADA);
        if (!possuiAtrasadas) {
            throw new RuntimeException("Não há sessões atrasadas para recalcular o plano!");
        }

        // 1. Identificar o nível do atraso por tópico (Qual foi a 1ª sessão que atrasou?)
        Map<Long, Integer> menorOrdinalAtrasadoPorTopico = new HashMap<>();
        for (SessaoEstudo s : plano.getSessoes()) {
            if (s.getStatus() == StatusSessao.ATRASADA) {
                menorOrdinalAtrasadoPorTopico.merge(s.getTopico().getId(), s.getTipo().ordinal(), Math::min);
            }
        }

        // 2. Aplicar o Efeito Dominó: Coletar a sessão atrasada E TODAS as subsequentes do mesmo tópico
        List<SessaoEstudo> iniciaisParaReagendar = new ArrayList<>();
        Map<Long, List<SessaoEstudo>> revisoesParaReagendarPorTopico = new HashMap<>();
        List<SessaoEstudo> todasParaReagendar = new ArrayList<>();

        for (SessaoEstudo s : plano.getSessoes()) {
            Long topicoId = s.getTopico().getId();
            if (menorOrdinalAtrasadoPorTopico.containsKey(topicoId)) {
                if (s.getTipo().ordinal() >= menorOrdinalAtrasadoPorTopico.get(topicoId)) {
                    todasParaReagendar.add(s);
                    if (s.getTipo() == TipoSessao.INICIAL) {
                        iniciaisParaReagendar.add(s);
                    } else {
                        revisoesParaReagendarPorTopico.computeIfAbsent(topicoId, k -> new ArrayList<>()).add(s);
                    }
                }
            }
        }

        // 3. Liberar o tempo ocupado
        Map<LocalDate, Integer> minutosOcupados = new HashMap<>();
        preencherHorariosComSessoesExistentes(minutosOcupados, usuarioId);
        liberarTempoSessoes(todasParaReagendar, minutosOcupados);

        LocalDate hoje = LocalDate.now();
        List<SessaoSemAlocacaoDTO> semAlocacao = new ArrayList<>();

        // Armazena a data real da última sessão alocada para basear as revisões
        Map<Long, LocalDate> dataBaseParaRevisao = new HashMap<>();

        // --- ETAPA 1: Reagendar INICIAIS Atrasados ---
        iniciaisParaReagendar.sort(Comparator.comparing(s -> s.getTopico().getDisciplina().getDataProva()));

        for (SessaoEstudo sessao : iniciaisParaReagendar) {
            LocalDate limite = sessao.getTopico().getDisciplina().getDataProva();
            LocalDate diaAlocado = encontrarProximoDiaDisponivel(hoje, limite, sessao.getDuracaoMinutos(), capacidadePorDia, minutosOcupados);

            if (diaAlocado != null) {
                sessao.setDataAgendada(diaAlocado);
                sessao.setStatus(StatusSessao.PENDENTE);
                alocarTempo(diaAlocado, sessao.getDuracaoMinutos(), minutosOcupados);
                dataBaseParaRevisao.put(sessao.getTopico().getId(), diaAlocado);
            } else {
                sessao.setStatus(StatusSessao.SEM_LOCACAO);
                semAlocacao.add(buildSemAlocacaoDTO(sessao));
            }
        }

        // --- ETAPA 2: Reagendar Revisões Afetadas (Spaced Repetition Dinâmico) ---
        int[] intervalosRevisao = {1, 6, 8, 15}; // R1, R2, R3, R4

        for (Map.Entry<Long, List<SessaoEstudo>> entry : revisoesParaReagendarPorTopico.entrySet()) {
            Long topicoId = entry.getKey();
            List<SessaoEstudo> revisoes = entry.getValue();
            revisoes.sort(Comparator.comparingInt(s -> s.getTipo().ordinal()));

            LocalDate dataBase = dataBaseParaRevisao.get(topicoId);
            if (dataBase == null) {
                int menorOrdinal = menorOrdinalAtrasadoPorTopico.get(topicoId);
                dataBase = plano.getSessoes().stream()
                        .filter(s -> s.getTopico().getId().equals(topicoId) && s.getTipo().ordinal() == (menorOrdinal - 1))
                        .map(SessaoEstudo::getDataAgendada)
                        .findFirst()
                        .orElse(hoje);
            }

            for (SessaoEstudo sessao : revisoes) {
                LocalDate limite = sessao.getTopico().getDisciplina().getDataProva();
                int indexIntervalo = sessao.getTipo().ordinal() - 1;

                LocalDate dataInicioBusca = dataBase.plusDays(intervalosRevisao[indexIntervalo]);

                if (dataInicioBusca.isAfter(limite)) {
                    sessao.setStatus(StatusSessao.SEM_LOCACAO);
                    semAlocacao.add(buildSemAlocacaoDTO(sessao));
                    continue;
                }

                LocalDate diaAlocado = encontrarProximoDiaDisponivel(dataInicioBusca, limite, sessao.getDuracaoMinutos(), capacidadePorDia, minutosOcupados);

                if (diaAlocado != null) {
                    sessao.setDataAgendada(diaAlocado);
                    sessao.setStatus(StatusSessao.PENDENTE);
                    alocarTempo(diaAlocado, sessao.getDuracaoMinutos(), minutosOcupados);
                    dataBase = diaAlocado;
                } else {
                    sessao.setStatus(StatusSessao.SEM_LOCACAO);
                    semAlocacao.add(buildSemAlocacaoDTO(sessao));
                }
            }
        }

        planoRepository.persist(plano);
        return new RecalculoResultadoDTO(mapper.toDTO(plano), semAlocacao.size(), semAlocacao);
    }

    /**
     * Encontra o próximo dia disponível para agendar uma sessão, respeitando a capacidade diária e a data limite.
     */
    private LocalDate encontrarProximoDiaDisponivel(LocalDate start, LocalDate limit, int duracaoNecessaria, Map<DayOfWeek, Integer> capacidadePorDia, Map<LocalDate, Integer> minutosOcupados) {
        LocalDate iterDate = start;

        while (!iterDate.isAfter(limit)) {
            int capacidadeDiaria = capacidadePorDia.getOrDefault(iterDate.getDayOfWeek(), 0);
            int ocupado = minutosOcupados.getOrDefault(iterDate, 0);

            if ((capacidadeDiaria - ocupado) >= duracaoNecessaria) {
                return iterDate;
            }
            iterDate = iterDate.plusDays(1);
        }
        return null;
    }

    /**
     * Devolve ao mapa de minutos ocupados o tempo reservado por um conjunto de sessões.
     */
    private void liberarTempoSessoes(List<SessaoEstudo> sessoes, Map<LocalDate, Integer> minutosOcupados) {
        for (SessaoEstudo sessao : sessoes) {
            minutosOcupados.merge(
                    sessao.getDataAgendada(),
                    sessao.getDuracaoMinutos(),
                    (atual, liberado) -> Math.max(0, atual - liberado));
        }
    }

    private SessaoSemAlocacaoDTO buildSemAlocacaoDTO(SessaoEstudo sessao) {
        return new SessaoSemAlocacaoDTO(
                sessao.getTopico().getDisciplina().getNome(),
                sessao.getTopico().getNome(),
                sessao.getTipo(),
                sessao.getDuracaoMinutos());
    }

    @Transactional
    public void excluirPlano(Long planoId) {
        PlanoEstudo planoEstudo = planoRepository.findById(planoId, getUsuarioLogadoId());
        if (planoEstudo != null) {
            planoRepository.delete(planoEstudo);
        }
    }

    private void alocarTempo(LocalDate data, int duracao, Map<LocalDate, Integer> minutosOcupados) {
        minutosOcupados.put(data, minutosOcupados.getOrDefault(data, 0) + duracao);
    }

    private void preencherHorariosComSessoesExistentes(Map<LocalDate, Integer> minutosOcupados, Long usuarioId) {
        List<SessaoEstudo> sessoesExistentes = sessaoEstudoRepository.findAllByUsuarioId(usuarioId);
        for (SessaoEstudo sessao : sessoesExistentes) {
            alocarTempo(sessao.getDataAgendada(), sessao.getDuracaoMinutos(), minutosOcupados);
        }
    }

    private Usuario getUsuarioLogado() {
        return loginService.getUsuarioLogado();
    }

    private Long getUsuarioLogadoId() {
        return loginService.getUsuarioLogado().getId();
    }
}