package br.edu.geradorplanoestudos.presentation;

import br.edu.geradorplanoestudos.model.dto.DisponibilidadeDTO;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.service.DisponibilidadeService;
import br.edu.geradorplanoestudos.service.LoginService;
import br.edu.geradorplanoestudos.service.UsuarioService;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Named
@ViewScoped
public class DisponibilidadeBean implements Serializable {

    @Inject
    DisponibilidadeService disponibilidadeService;

    @Inject
    LoginService loginService;

    private Usuario usuario;

    private List<DisponibilidadeDTO> disponibilidades = new ArrayList<>();
    private DisponibilidadeDTO selecionada;
    
    // Form fields
    private Long id;
    private DayOfWeek diaSemana;
    private Double horasDisponiveis;
    private Long usuarioId; // Será 1L no backend temporariamente

    @PostConstruct
    public void init() {
        this.usuario = loginService.getUsuarioLogado();
        listar();
    }

    public void listar() {
        disponibilidades = disponibilidadeService.buscarPorUsuarioId(usuario.getId());
    }

    public void nova() {
        this.id = null;
        this.diaSemana = null;
        this.horasDisponiveis = null;
        this.selecionada = null;
    }

    public void editar(DisponibilidadeDTO dto) {
        this.selecionada = dto;
        this.id = dto.id();
        this.diaSemana = dto.diaSemana();
        this.horasDisponiveis = dto.horasDisponiveis();
        this.usuario = dto.usuario();
    }

    public void salvar() {
        try {
            DisponibilidadeDTO dto = new DisponibilidadeDTO(id, diaSemana, horasDisponiveis, usuario);
            disponibilidadeService.salvar(dto);
            listar();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Disponibilidade salva com sucesso"));
        } catch (IllegalArgumentException e) {
            FacesContext.getCurrentInstance().validationFailed();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro de Validação", e.getMessage()));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().validationFailed();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao salvar", e.getMessage()));
        }
    }

    public void excluir(Long id) {
        try {
            disponibilidadeService.excluir(id);
            listar();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Disponibilidade excluída com sucesso"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao excluir", e.getMessage()));
        }
    }

    // Helpers
    public DayOfWeek[] getDiasSemana() {
        return DayOfWeek.values();
    }

    public String traduzirDia(DayOfWeek dia) {
        if (dia == null) return "";
        return dia.getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
    }

    // Getters and Setters
    public List<DisponibilidadeDTO> getDisponibilidades() { return disponibilidades; }
    public DisponibilidadeDTO getSelecionada() { return selecionada; }
    public void setSelecionada(DisponibilidadeDTO selecionada) { this.selecionada = selecionada; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public DayOfWeek getDiaSemana() { return diaSemana; }
    public void setDiaSemana(DayOfWeek diaSemana) { this.diaSemana = diaSemana; }
    public Double getHorasDisponiveis() { return horasDisponiveis; }
    public void setHorasDisponiveis(Double horasDisponiveis) { this.horasDisponiveis = horasDisponiveis; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
}
