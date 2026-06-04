package br.edu.geradorplanoestudos.presentation;

import br.edu.geradorplanoestudos.model.dto.DiaAtividadeDTO;
import br.edu.geradorplanoestudos.model.dto.PorcentagemDTO;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.service.DashboardService;
import br.edu.geradorplanoestudos.service.LoginService;
import br.edu.geradorplanoestudos.service.UsuarioService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class DashboardBean {

    @Inject
    LoginService loginService;

    @Inject
    DashboardService dashboardService;

    private Usuario usuario;

    private List<PorcentagemDTO> porcentagemDTOS = new ArrayList<>();
    private Integer streak = 0;
    private Long sessoesPendentesHoje = 0L;

    @PostConstruct()
    public void init() {
        usuario = loginService.getUsuarioLogado();
        carregarDados();
    }

    public void carregarDados() {
        porcentagemDTOS = dashboardService.calcularPorcentagem(usuario.getId());
        streak = dashboardService.calcularStreak(usuario.getId());
        sessoesPendentesHoje = dashboardService.getSessoesPendentesHoje(usuario.getId());
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<PorcentagemDTO> getPorcentagemDTOS() {
        return porcentagemDTOS;
    }

    public void setPorcentagemDTOS(List<PorcentagemDTO> porcentagemDTOS) {
        this.porcentagemDTOS = porcentagemDTOS;
    }

    public Integer getStreak() {
        return streak;
    }

    public void setStreak(Integer streak) {
        this.streak = streak;
    }

    public Long getSessoesPendentesHoje() {
        return sessoesPendentesHoje;
    }

    public void setSessoesPendentesHoje(Long sessoesPendentesHoje) {
        this.sessoesPendentesHoje = sessoesPendentesHoje;
    }

}
