package br.edu.geradorplanoestudos.presentation;

import br.edu.geradorplanoestudos.model.dto.DiaAtividadeDTO;
import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.dto.PlanoEstudoDTO;
import br.edu.geradorplanoestudos.model.dto.PorcentagemDTO;
import br.edu.geradorplanoestudos.model.entity.PlanoEstudo;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.service.*;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class DashboardBean {

    @Inject
    LoginService loginService;

    @Inject
    DashboardService dashboardService;

    @Inject
    DisciplinaService disciplinaService;

    @Inject
    GeradorPlanoService geradorPlanoService;

    private Usuario usuario;

    private PlanoEstudoDTO planoEstudoSelecionado;

    private List<PorcentagemDTO> porcentagemDTOS = new ArrayList<>();
    private Integer streak = 0;
    private Long sessoesPendentesHoje = 0L;
    private Integer quantidadeProvas = 0;

    @PostConstruct()
    public void init() {
        usuario = loginService.getUsuarioLogado();
        carregarDados();
        carregarProvas();
    }

    public void carregarDados() {
        porcentagemDTOS = dashboardService.calcularPorcentagem(usuario.getId());
        streak = dashboardService.calcularStreak(usuario.getId());
        sessoesPendentesHoje = dashboardService.getSessoesPendentesHoje(usuario.getId());
    }

    public void carregarProvas() {
        List<DisciplinaDTO> disciplinaDTOList = disciplinaService.listarTodasPorUsuarioId();
        List<LocalDate> provas = new ArrayList<>();

        for(DisciplinaDTO disciplinaDTO : disciplinaDTOList) {
            provas.add(disciplinaDTO.dataProva());
        }

        quantidadeProvas = provas.size();
    }

    public void excluirPlanoEstudo() {
        try {
            geradorPlanoService.excluirPlano(planoEstudoSelecionado.id());
            carregarDados();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Plano de estudo excluído com sucesso"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao excluir", e.getMessage()));
        }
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

    public Integer getQuantidadeProvas() {
        return this.quantidadeProvas;
    }

    public void setQuantidadeProvas(Integer provas) {
        this.quantidadeProvas += provas;
    }

    public PlanoEstudoDTO getPlanoEstudoSelecionado() {
        return this.planoEstudoSelecionado;
    }

    public void setPlanoEstudoSelecionado(PlanoEstudoDTO planoEstudoSelecionado) {
        this.planoEstudoSelecionado = planoEstudoSelecionado;
    }
}
