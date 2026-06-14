package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.PlanoEstudoDTO;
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

    private static final LocalDate DATA_SEM_LOCACAO = LocalDate.of(9999, 12, 31);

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

            if (topicos.isEmpty()) {
                throw new IllegalArgumentException("A disciplina selecionada " + "`" +disciplina.getNome() + "`" + " não possui tópicos cadastrados.");
            }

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
     * Recalcula todos os planos de estudo do usuário que possuem sessões de estudo pendentes e atrasadas.
     * As sessões atrasadas e as futuras sessões pendentes do plano são reorganizadas a partir da data atual,
     * tentando encontrar novos horários disponíveis.
     */
    @Transactional
    public void recalcularPlanosComSessoesAtrasadas() {
        Long usuarioId = getUsuarioLogadoId();
        List<PlanoEstudo> planosDoUsuario = planoRepository.findByUsuarioId(usuarioId);

        if (planosDoUsuario.isEmpty()) {
            throw new IllegalStateException("O usuário não possui planos de estudo para recalcular.");
        }

        // Mapear capacidade por dia (Convertendo horas para minutos)
        List<Disponibilidade> disponibilidades = disponibilidadeRepository.findByUsuarioId(usuarioId);
        if (disponibilidades.isEmpty()) {
            throw new IllegalStateException("A disponibilidade de horários não foi configurada para o usuário.");
        }
        Map<DayOfWeek, Integer> capacidadePorDia = disponibilidades.stream()
                .collect(Collectors.toMap(Disponibilidade::getDiaSemana, d -> (int) (d.getHorasDisponiveis() * 60)));

        // Mapa global de ocupação do usuário
        Map<LocalDate, Integer> minutosOcupados = new HashMap<>();
        preencherHorariosComSessoesExistentes(minutosOcupados, usuarioId);

        LocalDate hoje = LocalDate.now();

        for (PlanoEstudo plano : planosDoUsuario) {
            Set<Topico> topicosParaRecalcular = plano.getSessoes().stream()
                    .filter(s -> s.getStatus() == StatusSessao.ATRASADA && s.getDataAgendada().isBefore(hoje))
                    .map(SessaoEstudo::getTopico)
                    .collect(Collectors.toSet());

            if (topicosParaRecalcular.isEmpty()) {
                throw new IllegalArgumentException("Não há sessões atrasadas para recalcular");
            }

            List<SessaoEstudo> sessoesIniciaisParaReagendar = new ArrayList<>();
            List<SessaoEstudo> sessoesRevisaoParaReagendar = new ArrayList<>();
            Map<Topico, LocalDate> novasDatasBase = new HashMap<>();

            for (Topico topico : topicosParaRecalcular) {
                List<SessaoEstudo> sessoesDoTopico = plano.getSessoes().stream()
                        .filter(s -> s.getTopico().equals(topico))
                        .collect(Collectors.toList());

                List<SessaoEstudo> sessoesConcluidas = sessoesDoTopico.stream()
                        .filter(s -> s.getStatus() == StatusSessao.CONCLUIDA)
                        .collect(Collectors.toList());

                List<SessaoEstudo> sessoesAtrasadas = sessoesDoTopico.stream()
                        .filter(s -> s.getStatus() == StatusSessao.ATRASADA || s.getDataAgendada().equals(LocalDate.now()))
                        .collect(Collectors.toList());

                List<SessaoEstudo> sessoesRevisao = sessoesDoTopico.stream()
                        .filter(this::isRevisao)
                        .collect(Collectors.toList());

                List<SessaoEstudo> sessoesParaApagar = sessoesDoTopico.stream()
                        .filter(s -> s.getStatus() != StatusSessao.CONCLUIDA)
                        .collect(Collectors.toList());

                liberarTempoSessoes(sessoesParaApagar, minutosOcupados);
                plano.getSessoes().removeAll(sessoesParaApagar);
                if (!sessoesAtrasadas.isEmpty()) {
                    sessaoEstudoRepository.deleteBySessoes(sessoesAtrasadas);
                }

                LocalDate dataBase = sessoesConcluidas.stream()
                        .map(SessaoEstudo::getDataAgendada)
                        .max(LocalDate::compareTo)
                        .orElse(null);
                novasDatasBase.put(topico, dataBase);

                boolean inicialConcluida = sessoesConcluidas.stream().anyMatch(s -> s.getTipo() == TipoSessao.INICIAL);
                if (!inicialConcluida) {
                    sessoesIniciaisParaReagendar.add(new SessaoEstudo(null, TipoSessao.INICIAL, 60, topico, plano));
                }

                TipoSessao[] tiposRevisao = {TipoSessao.REVISAO_1, TipoSessao.REVISAO_2, TipoSessao.REVISAO_3, TipoSessao.REVISAO_4};
                for (TipoSessao tipo : tiposRevisao) {
                    boolean revisaoConcluida = sessoesConcluidas.stream().anyMatch(s -> s.getTipo() == tipo);
                    if (!revisaoConcluida) {
                        sessoesRevisaoParaReagendar.add(new SessaoEstudo(null, tipo, 30, topico, plano));
                    }
                }
            }

            // Etapa 1: Agendar todas as sessões iniciais primeiro
            for (SessaoEstudo sessaoInicial : sessoesIniciaisParaReagendar) {
                LocalDate dataLimite = sessaoInicial.getTopico().getDisciplina().getDataProva();
                LocalDate novaData = encontrarProximoDiaDisponivel(hoje, dataLimite, sessaoInicial.getDuracaoMinutos(), capacidadePorDia, minutosOcupados);

                if (novaData != null) {
                    sessaoInicial.setDataAgendada(novaData);
                    sessaoInicial.setStatus(StatusSessao.PENDENTE);
                    alocarTempo(novaData, sessaoInicial.getDuracaoMinutos(), minutosOcupados);
                    novasDatasBase.put(sessaoInicial.getTopico(), novaData);
                } else {
                    sessaoInicial.setStatus(StatusSessao.SEM_LOCACAO);
                    sessaoInicial.setDataAgendada(DATA_SEM_LOCACAO);
                }
                plano.addSessao(sessaoInicial);
            }

            // Etapa 2: Agendar as sessões de revisão
            int[] intervalosRevisao = {2, 5, 7, 9};
            sessoesRevisaoParaReagendar.sort(Comparator.comparing(SessaoEstudo::getTipo));

            for (SessaoEstudo sessaoRevisao : sessoesRevisaoParaReagendar) {
                LocalDate dataBase = novasDatasBase.get(sessaoRevisao.getTopico());
                if (dataBase != null) {
                    int idx = sessaoRevisao.getTipo().ordinal() - 1;
                    LocalDate target = dataBase.plusDays(intervalosRevisao[idx]);
                    LocalDate dataLimite = sessaoRevisao.getTopico().getDisciplina().getDataProva();

                    if (target.isAfter(dataLimite)) {
                        sessaoRevisao.setStatus(StatusSessao.SEM_LOCACAO);
                        sessaoRevisao.setDataAgendada(DATA_SEM_LOCACAO);
                        novasDatasBase.remove(sessaoRevisao.getTopico()); 
                    } else {
                        LocalDate novaData = encontrarProximoDiaDisponivel(target, dataLimite, sessaoRevisao.getDuracaoMinutos(), capacidadePorDia, minutosOcupados);
                        if (novaData != null) {
                            sessaoRevisao.setDataAgendada(novaData);
                            sessaoRevisao.setStatus(StatusSessao.PENDENTE);
                            alocarTempo(novaData, sessaoRevisao.getDuracaoMinutos(), minutosOcupados);
                            novasDatasBase.put(sessaoRevisao.getTopico(), novaData);
                        } else {
                            sessaoRevisao.setStatus(StatusSessao.SEM_LOCACAO);
                            sessaoRevisao.setDataAgendada(DATA_SEM_LOCACAO);
                            novasDatasBase.remove(sessaoRevisao.getTopico());
                        }
                    }
                } else {
                    sessaoRevisao.setStatus(StatusSessao.SEM_LOCACAO);
                    sessaoRevisao.setDataAgendada(DATA_SEM_LOCACAO);
                }
                plano.addSessao(sessaoRevisao);
            }
        }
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
            if (sessao.getDataAgendada() != null) {
                minutosOcupados.merge(
                        sessao.getDataAgendada(),
                        sessao.getDuracaoMinutos(),
                        (atual, liberado) -> Math.max(0, atual - liberado));
            }
        }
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

    private boolean isRevisao(SessaoEstudo sessao) {
        return sessao.getTipo().equals(TipoSessao.REVISAO_1) || sessao.getTipo().equals(TipoSessao.REVISAO_2) || sessao.getTipo().equals(TipoSessao.REVISAO_3) || sessao.getTipo().equals(TipoSessao.REVISAO_4);
    }

    private Usuario getUsuarioLogado() {
        return loginService.getUsuarioLogado();
    }

    private Long getUsuarioLogadoId() {
        return loginService.getUsuarioLogado().getId();
    }
}
