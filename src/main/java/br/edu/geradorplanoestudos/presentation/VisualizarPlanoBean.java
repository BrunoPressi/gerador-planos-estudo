package br.edu.geradorplanoestudos.presentation;

import br.edu.geradorplanoestudos.model.dto.SessaoEstudoDTO;
import br.edu.geradorplanoestudos.service.SessaoEstudoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.DefaultScheduleEvent;
import org.primefaces.model.DefaultScheduleModel;
import org.primefaces.model.ScheduleModel;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Named
@ViewScoped
public class VisualizarPlanoBean implements Serializable {

    @Inject
    SessaoEstudoService sessaoEstudoService;

    private ScheduleModel scheduleModel;

    @PostConstruct
    public void init() {
        scheduleModel = new DefaultScheduleModel();
        carregarSessoes();
    }

    public void carregarSessoes() {
        // Hardcoded usuarioId = 1L (RBAC is deferred to Phase 2)
        Long usuarioId = 1L;
        List<SessaoEstudoDTO> sessoes = sessaoEstudoService.buscarTodasSessoesPorUsuario(usuarioId);
        
        for (SessaoEstudoDTO sessao : sessoes) {
            String titulo = sessao.topico().nome() + " (" + sessao.tipo() + ")";
            LocalDateTime dataInicio = sessao.dataAgendada().atStartOfDay(); 
            LocalDateTime dataFim = dataInicio.plusMinutes(sessao.duracaoMinutos());
            
            String cssClass = sessao.status().name().toLowerCase(); // Para customização de cores se necessário
            
            DefaultScheduleEvent<?> event = DefaultScheduleEvent.builder()
                    .title(titulo)
                    .startDate(dataInicio)
                    .endDate(dataFim)
                    .allDay(true)
                    .description("Tópico: " + sessao.topico().nome() + " - Duração: " + sessao.duracaoMinutos() + " min")
                    .styleClass(cssClass)
                    .data(sessao)
                    .build();
            
            scheduleModel.addEvent(event);
        }
    }

    public ScheduleModel getScheduleModel() {
        return scheduleModel;
    }
}