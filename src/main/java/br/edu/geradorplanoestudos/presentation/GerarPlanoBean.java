package br.edu.geradorplanoestudos.presentation;

import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.service.DisciplinaService;
import br.edu.geradorplanoestudos.service.GeradorPlanoService;
import br.edu.geradorplanoestudos.service.LoginService;
import br.edu.geradorplanoestudos.service.UsuarioService;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Named
@RequestScoped
public class GerarPlanoBean {

    @Inject
    GeradorPlanoService geradorPlanoService;

    @Inject
    DisciplinaService disciplinaService;

    @Inject
    LoginService loginService;

    private String nomePlano;
    private LocalDate dataInicio;
    private List<DisciplinaDTO> disciplinasDisponiveis;
    private List<DisciplinaDTO> disciplinasSelecionadas;

    private LocalDate hoje = LocalDate.now();

    @PostConstruct
    public void init() {
        this.dataInicio = LocalDate.now();
        this.disciplinasDisponiveis = disciplinaService.listarTodasPorUsuarioId();
        this.disciplinasSelecionadas = new ArrayList<>();
        // Pre-select all by default
        if (this.disciplinasDisponiveis != null) {
            this.disciplinasSelecionadas = new ArrayList<>(this.disciplinasDisponiveis);
        }
    }

    public void gerarPlano() {
        if (disciplinasSelecionadas == null || disciplinasSelecionadas.isEmpty()) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Selecione pelo menos uma disciplina."));
            return;
        }

        try {
            // Hardcoded usuarioId = 1L since RBAC is deferred/mocked in Phase 2
            Long usuarioId = 1L;
            List<Long> disciplinasIds = disciplinasSelecionadas.stream()
                .map(DisciplinaDTO::id)
                .collect(Collectors.toList());
            geradorPlanoService.gerarPlano(nomePlano, dataInicio, disciplinasIds);
            
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Plano de estudo gerado com sucesso!"));
        } catch (IllegalArgumentException e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", e.getMessage()));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro inesperado", "Ocorreu um erro ao gerar o plano."));
        }
    }

    public String getNomePlano() {
        return nomePlano;
    }

    public void setNomePlano(String nomePlano) {
        this.nomePlano = nomePlano;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public List<DisciplinaDTO> getDisciplinasDisponiveis() {
        return disciplinasDisponiveis;
    }

    public void setDisciplinasDisponiveis(List<DisciplinaDTO> disciplinasDisponiveis) {
        this.disciplinasDisponiveis = disciplinasDisponiveis;
    }

    public List<DisciplinaDTO> getDisciplinasSelecionadas() {
        return disciplinasSelecionadas;
    }

    public void setDisciplinasSelecionadas(List<DisciplinaDTO> disciplinasSelecionadas) {
        this.disciplinasSelecionadas = disciplinasSelecionadas;
    }

    public LocalDate getHoje() {
        return this.hoje;
    }
}