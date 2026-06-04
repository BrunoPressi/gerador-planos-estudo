package br.edu.geradorplanoestudos.presentation;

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

    @PostConstruct()
    public void init() {
        usuario = loginService.getUsuarioLogado();
        exibirPorcentagem();
        exibirStreak();
    }

    public void exibirPorcentagem() {
        porcentagemDTOS = dashboardService.calcularPorcentagem(usuario.getId());
    }

    public void exibirStreak() {
        streak = dashboardService.calcularStreak(usuario.getId());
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
}
