package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.PlanoEstudoDTO;
import br.edu.geradorplanoestudos.model.entity.*;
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
     * Calcula as datas de revisão baseadas no algoritmo de Spaced Repetition.
     * 
     * @param dataEstudoInicial A data em que o tópico foi estudado pela primeira vez.
     * @return Lista com as 4 datas projetadas para as revisões.
     */
    public List<LocalDate> calcularDatasRevisao(LocalDate dataEstudoInicial) {
        return Arrays.asList(
            dataEstudoInicial.plusDays(1),
            dataEstudoInicial.plusDays(7),
            dataEstudoInicial.plusDays(15),
            dataEstudoInicial.plusDays(30)
        );
    }

    /**
     * Gera um novo Plano de Estudos através do Algoritmo Guloso (Greedy Approach).
     * 
     * O algoritmo organiza os tópicos sequencialmente através dos dias disponíveis 
     * (respeitando as horas configuradas), também agendando sessões de revisão via
     * Spaced Repetition nas janelas livres.
     */
    @Transactional
    public PlanoEstudoDTO gerarPlano(String nome, LocalDate dataInicio, List<Long> disciplinasIds) {
        List<Disciplina> disciplinas = disciplinasIds.stream()
                .map((id -> disciplinaRepository.findById(id, getUsuarioLogadoId())))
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

        for (Disciplina disciplina : disciplinas) {
            List<Topico> topicos = new ArrayList<>(disciplina.getTopicos());

            if (topicos.isEmpty()) {
                throw new IllegalArgumentException("Nenhum tópico foi configurado para esta disciplina.");
            }

            // Ordenar tópicos por sua ordem lógica de aprendizado
            topicos.sort(Comparator.comparing(Topico::getOrdem));

            LocalDate currentDate = dataInicio;

            for (Topico topico : topicos) {
                // Encontrar o próximo dia livre para o estudo inicial
                LocalDate diaEstudo = encontrarProximoDiaDisponivel(currentDate, disciplina.getDataProva(), DURACAO_ESTUDO_MINUTOS, capacidadePorDia, minutosOcupados);
                
                if (diaEstudo == null) {
                    // Fallback: Se não houver janela viável antes da prova, forçaremos no último dia (dataProva). 
                    // Em um sistema final emitiríamos um aviso (User Story 7 / Edge Cases).
                    diaEstudo = disciplina.getDataProva();
                }

                // Agendar Sessão Inicial
                SessaoEstudo inicial = new SessaoEstudo(diaEstudo, TipoSessao.INICIAL, DURACAO_ESTUDO_MINUTOS, topico, plano);
                plano.addSessao(inicial);
                alocarTempo(diaEstudo, DURACAO_ESTUDO_MINUTOS, minutosOcupados);

                // Agendar Revisões
                List<LocalDate> datasRevisaoTarget = calcularDatasRevisao(diaEstudo);
                TipoSessao[] tiposRevisao = {TipoSessao.REVISAO_1, TipoSessao.REVISAO_2, TipoSessao.REVISAO_3, TipoSessao.REVISAO_4};

                for (int i = 0; i < datasRevisaoTarget.size(); i++) {
                    LocalDate target = datasRevisaoTarget.get(i);
                    // Nunca revisar após a data da prova daquela disciplina
                    if (target.isAfter(disciplina.getDataProva())) {
                        continue; 
                    }
                    
                    LocalDate diaRevisao = encontrarProximoDiaDisponivel(target, disciplina.getDataProva(), DURACAO_REVISAO_MINUTOS, capacidadePorDia, minutosOcupados);
                    if (diaRevisao == null) {
                        diaRevisao = disciplina.getDataProva();
                    }
                    
                    SessaoEstudo revisao = new SessaoEstudo(diaRevisao, tiposRevisao[i], DURACAO_REVISAO_MINUTOS, topico, plano);
                    plano.addSessao(revisao);
                    alocarTempo(diaRevisao, DURACAO_REVISAO_MINUTOS, minutosOcupados);
                }
                
                // Atualizar pointer para a distribuição sequencial avançar
                currentDate = diaEstudo;
            }
        }

        planoRepository.persist(plano);
        return mapper.toDTO(plano);
    }

    /**
     * Encontra o próximo dia disponível para agendar uma sessão, respeitando a capacidade diária e a data limite.
     *
     * @param start             A data inicial para começar a busca.
     * @param limit             A data final (limite) da busca (ex: data da prova).
     * @param duracaoNecessaria A duração em minutos da sessão a ser agendada.
     * @param capacidadePorDia  Um mapa com a capacidade total de estudo (em minutos) para cada dia da semana.
     * @param minutosOcupados   Um mapa que rastreia os minutos já agendados em cada data específica.
     * @return A data do próximo dia disponível, ou null se nenhum dia for encontrado antes do limite.
     */
    private LocalDate encontrarProximoDiaDisponivel(LocalDate start, LocalDate limit, int duracaoNecessaria, Map<DayOfWeek, Integer> capacidadePorDia, Map<LocalDate, Integer> minutosOcupados) {
        // Inicia um 'ponteiro' de data que vai caminhar dia a dia a partir da data de início.
        LocalDate iterDate = start;

        // O loop continua enquanto a data atual não ultrapassar a data limite.
        while (!iterDate.isAfter(limit)) {
            // Pega a capacidade total de estudo para este dia da semana (ex: 120 min para uma segunda-feira).
            // Se o usuário não configurou nada para este dia, o valor padrão é 0.
            int capacidadeDiaria = capacidadePorDia.getOrDefault(iterDate.getDayOfWeek(), 0);
            // Pega o tempo que já foi agendado para esta data específica.
            // Se nada foi agendado ainda, o valor padrão é 0.
            int ocupado = minutosOcupados.getOrDefault(iterDate, 0);

            // VERIFICAÇÃO PRINCIPAL: O tempo restante no dia é suficiente para a nova sessão?
            if ((capacidadeDiaria - ocupado) >= duracaoNecessaria) {
                // Se sim, encontramos um dia com espaço suficiente. Retorna a data.
                return iterDate;
            }
            // Se não há espaço neste dia, avança para o próximo dia e o loop continua.
            iterDate = iterDate.plusDays(1);
        }
        return null; // Não encontrou espaço antes do limite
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
