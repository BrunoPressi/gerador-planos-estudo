package br.edu.geradorplanoestudos.presentation;

import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.dto.SessaoEstudoDTO;
import br.edu.geradorplanoestudos.model.enums.StatusSessao;
import br.edu.geradorplanoestudos.service.DisciplinaService;
import br.edu.geradorplanoestudos.service.GeradorPlanoService;
import br.edu.geradorplanoestudos.service.SessaoEstudoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultScheduleEvent;
import org.primefaces.model.DefaultScheduleModel;
import org.primefaces.model.ScheduleModel;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class VisualizarPlanoBean implements Serializable {

    @Inject
    SessaoEstudoService sessaoEstudoService;

    @Inject
    DisciplinaService disciplinaService;

    @Inject
    GeradorPlanoService geradorPlanoService;

    private ScheduleModel scheduleModel;
    private List<SessaoEstudoDTO> sessaoEstudoDTOS = new ArrayList<>();
    private List<SessaoEstudoDTO> sessoesSemAlocacao = new ArrayList<>();
    private List<DisciplinaDTO> provas = new ArrayList<>();

    @PostConstruct
    public void init() {
        scheduleModel = new DefaultScheduleModel();
        sessaoEstudoService.marcarSessoesComoAtrasada();
        carregarSessoes();
        carregarSessoesNaoAlocadas();
        carregarProvas();
        if (sessoesSemAlocacao.size() > 0) {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Atenção!!",
                    "Há sessões sem alocação no plano devido a falta de disponibilidade!!"
            );

            FacesContext.getCurrentInstance().addMessage(null, message);
        }
    }

    public void recalcularPlano() {
        try {
            Long planoId = sessaoEstudoDTOS.getFirst().planoId();
            geradorPlanoService.recalcularPlanosComSessoesAtrasadas();
            scheduleModel = new DefaultScheduleModel();
            carregarSessoes();
            carregarProvas();
            carregarSessoesNaoAlocadas();
            if (sessoesSemAlocacao.size() > 0) {
                FacesMessage message = new FacesMessage(
                        FacesMessage.SEVERITY_ERROR,
                        "Atenção!!",
                        "Há sessões sem alocação no plano devido a falta de disponibilidade!!"
                );

                FacesContext.getCurrentInstance().addMessage(null, message);
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao recalcular plano", e.getMessage()));
        }
    }

    public void carregarSessoesNaoAlocadas(){
        this.sessoesSemAlocacao = sessaoEstudoDTOS.stream().filter((s) -> s.status().equals(StatusSessao.SEM_LOCACAO)).toList();
    }

    public List<SessaoEstudoDTO> carregarSessoes() {
        List<SessaoEstudoDTO> sessoes = sessaoEstudoService.buscarTodasSessoesPorUsuario();
        this.sessaoEstudoDTOS = sessoes;
        
        for (SessaoEstudoDTO sessao : sessoes) {

            if (sessao.status().equals(StatusSessao.SEM_LOCACAO) || sessao.dataAgendada() == null) {
                break;
            }

            String titulo = sessao.topico().nome() + " (" + sessao.tipo() + ")";
            LocalDateTime dataInicio = sessao.dataAgendada().atStartOfDay(); 
            LocalDateTime dataFim = dataInicio.plusMinutes(sessao.duracaoMinutos());
            
            String cssClass = sessao.status().name().toLowerCase(); // Para customização de cores se necessário
            
            DefaultScheduleEvent<?> event = DefaultScheduleEvent.builder()
                    .title(titulo)
                    .startDate(dataInicio)
                    .endDate(dataFim)
                    .allDay(true)
                    .description("Tópico: " + sessao.topico().nome() + ", Disciplina: " + sessao.topico().disciplinaNome() + " - Duração: " + sessao.duracaoMinutos() + " min")
                    .styleClass(cssClass)
                    .data(sessao)
                    .build();
            
            scheduleModel.addEvent(event);
        }

        return sessoes;
    }

    public List<DisciplinaDTO> carregarProvas() {
        List<DisciplinaDTO> disciplinasList = disciplinaService.listarTodasPorUsuarioId();
        this.provas = disciplinasList;

        for(DisciplinaDTO disciplinaDTO : disciplinasList) {
            LocalDateTime dataProva = disciplinaDTO.dataProva().atStartOfDay();
            String titulo = "Prova de " + disciplinaDTO.nome();

            DefaultScheduleEvent<?> event = DefaultScheduleEvent.builder()
                    .title(titulo)
                    .startDate(dataProva)
                    .endDate(dataProva)
                    .allDay(true)
                    .data(disciplinaDTO)
                    .build();

            scheduleModel.addEvent(event);
        }
        return disciplinasList;
    }

    public void onEventSelect(SelectEvent<DefaultScheduleEvent<SessaoEstudoDTO>> event) {
        DefaultScheduleEvent<SessaoEstudoDTO> scheduleEvent = event.getObject();
        sessaoEstudoService.marcarSessaoComoConcluida(scheduleEvent.getData().id());
        scheduleModel = new DefaultScheduleModel();
        carregarSessoes();
        carregarProvas();
    }

    public ScheduleModel getScheduleModel() {
        return scheduleModel;
    }

    public boolean sessaoEstudoIsEmpty() {
        return !sessaoEstudoDTOS.isEmpty();
    }

    public List<SessaoEstudoDTO> getSessaoEstudoDTOS() {
        return sessaoEstudoDTOS;
    }

    public List<DisciplinaDTO> getProvas() {
        return provas;
    }

    public void setProvas(List<DisciplinaDTO> provas) {
        this.provas = provas;
    }

    public List<SessaoEstudoDTO> getSessoesSemAlocacao() {
        return sessoesSemAlocacao;
    }
}