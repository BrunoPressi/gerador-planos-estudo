package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.PorcentagemDTO;
import br.edu.geradorplanoestudos.model.entity.PlanoEstudo;
import br.edu.geradorplanoestudos.model.entity.SessaoEstudo;
import br.edu.geradorplanoestudos.model.enums.StatusSessao;
import br.edu.geradorplanoestudos.model.mapper.PlanoEstudoMapper;
import br.edu.geradorplanoestudos.repository.PlanoEstudoRepository;
import br.edu.geradorplanoestudos.repository.SessaoEstudoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class DashboardService {

    @Inject
    PlanoEstudoRepository planoEstudoRepository;

    @Inject
    SessaoEstudoRepository sessaoEstudoRepository;

    @Inject
    PlanoEstudoMapper planoEstudoMapper;

    @Inject
    LoginService loginService;

    @Transactional()
    public List<PorcentagemDTO> calcularPorcentagem() {
        List<PlanoEstudo> planoEstudoList = planoEstudoRepository.findByUsuarioId(getUsuarioLogadoId());
        List<PorcentagemDTO> porcentagemDTOS = new ArrayList<>();

        for (PlanoEstudo planoEstudo : planoEstudoList) {
            List<SessaoEstudo> sessaoEstudoList = planoEstudo.getSessoes();

            List<SessaoEstudo> sessaoEstudoConcluidas = sessaoEstudoList
                    .stream()
                    .filter((s) -> s.getStatus() == StatusSessao.CONCLUIDA)
                    .toList();


            Integer totalSessoes = sessaoEstudoList.size();
            Integer totalSessoesConcluidas = sessaoEstudoConcluidas.size();
            Double porcentagemConclusao = 0.0;
            if (totalSessoes > 0) {
                porcentagemConclusao = ((double) totalSessoesConcluidas / totalSessoes) * 100;
            }

            planoEstudo.setPorcentagemConclusao(porcentagemConclusao);
            planoEstudoRepository.update(planoEstudo);

            PorcentagemDTO porcentagemDTO = new PorcentagemDTO(porcentagemConclusao, planoEstudoMapper.toDTO(planoEstudo));
            porcentagemDTOS.add(porcentagemDTO);
        }
        return porcentagemDTOS;
    }

    public Integer calcularStreak() {
        List<java.time.LocalDate> datasConcluidas = sessaoEstudoRepository.findDistinctConcludedDatesByUsuario(getUsuarioLogadoId());

        if (datasConcluidas.isEmpty()) {
            return 0;
        }

        java.time.LocalDate hoje = java.time.LocalDate.now();
        java.time.LocalDate ultimaData = datasConcluidas.get(0);

        // Se a última sessão concluída não foi hoje nem ontem, o streak foi quebrado
        if (!ultimaData.equals(hoje) && !ultimaData.equals(hoje.minusDays(1))) {
            return 0;
        }

        int streak = 1;
        for (int i = 0; i < datasConcluidas.size() - 1; i++) {
            java.time.LocalDate dataAtual = datasConcluidas.get(i);
            java.time.LocalDate dataAnterior = datasConcluidas.get(i + 1);

            if (dataAtual.minusDays(1).equals(dataAnterior)) {
                streak++;
            } else {
                break;
            }
        }

        return streak;
    }

    public long getSessoesPendentesHoje() {
        return sessaoEstudoRepository.findByDataAgendadaAndUsuarioId(java.time.LocalDate.now(), getUsuarioLogadoId())
                .stream()
                .filter(s -> s.getStatus() == StatusSessao.PENDENTE)
                .count();
    }

    private Long getUsuarioLogadoId() {
        return loginService.getUsuarioLogado().getId();
    }
}
