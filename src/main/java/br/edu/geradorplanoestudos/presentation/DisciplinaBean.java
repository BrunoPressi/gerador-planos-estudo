package br.edu.geradorplanoestudos.presentation;

import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.dto.TopicoDTO;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.service.DisciplinaService;
import br.edu.geradorplanoestudos.service.LoginService;
import br.edu.geradorplanoestudos.service.TopicoService;
import br.edu.geradorplanoestudos.service.UsuarioService;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class DisciplinaBean implements Serializable {

    @Inject
    DisciplinaService disciplinaService;

    @Inject
    LoginService loginService;

    @Inject
    TopicoService topicoService;

    private Usuario usuario;

    private List<DisciplinaDTO> disciplinas = new ArrayList<>();
    private DisciplinaDTO selecionada;
    
    // Form fields for Disciplina
    private Long id;
    private String nome;
    private LocalDate dataProva;
    private String professor;
    private Integer creditos;
    private String curso;

    // Form fields for Topico
    private Long topicoId;
    private String nomeTopico;
    private String descricaoTopico;
    private Integer ordemTopico;
    private List<TopicoDTO> topicosSelecionados = new ArrayList<>();

    @PostConstruct
    public void init() {
        this.usuario = loginService.getUsuarioLogado();
        listar();
    }

    public void listar() {
        disciplinas = disciplinaService.listarTodasPorUsuarioId(usuario.getId());
    }

    public void nova() {
        this.id = null;
        this.nome = null;
        this.dataProva = null;
        this.professor = null;
        this.creditos = null;
        this.curso = null;
        this.selecionada = null;
        this.topicosSelecionados = new ArrayList<>();
        this.topicoId = null;
        this.nomeTopico = null;
        this.descricaoTopico = null;
        this.ordemTopico = null;
    }

    public void editar(DisciplinaDTO dto) {
        this.selecionada = dto;
        this.id = dto.id();
        this.nome = dto.nome();
        this.dataProva = dto.dataProva();
        this.professor = dto.professor();
        this.creditos = dto.creditos();
        this.curso = dto.curso();
        this.topicosSelecionados = topicoService.listarPorDisciplina(dto.id());
    }

    public void prepararNovoTopico(DisciplinaDTO dto) {
        this.selecionada = dto;
        this.id = dto.id();
        this.topicoId = null;
        this.nomeTopico = null;
        this.descricaoTopico = null;
        this.ordemTopico = null;
    }

    public void prepararListagemTopicos(DisciplinaDTO dto) {
        this.selecionada = dto;
        this.id = dto.id();
        this.topicosSelecionados = topicoService.listarPorDisciplina(dto.id());
    }

    public void salvar() {
        try {
            DisciplinaDTO dto = new DisciplinaDTO(id, nome, dataProva, professor, creditos, curso, usuario, null);
            System.out.println(this.usuario.getId());
            disciplinaService.salvar(dto);
            listar();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Disciplina salva com sucesso"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao salvar", e.getMessage()));
        }
    }

    public void excluir(Long id) {
        try {
            disciplinaService.excluir(id);
            listar();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Disciplina excluída com sucesso"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao excluir", e.getMessage()));
        }
    }

    public void adicionarTopico() {
        if (id == null) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Aviso", "Salve a disciplina antes de adicionar tópicos"));
            return;
        }
        try {
            Integer ordem = (topicoId == null) ? topicosSelecionados.size() + 1 : ordemTopico;
            TopicoDTO novoTopico = new TopicoDTO(topicoId, nomeTopico, descricaoTopico, ordem);
            topicoService.salvar(id, novoTopico);
            topicosSelecionados = topicoService.listarPorDisciplina(id);
            topicoId = null;
            nomeTopico = null;
            descricaoTopico = null;
            ordemTopico = null;
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Tópico salvo com sucesso"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao salvar tópico", e.getMessage()));
        }
    }

    public void editarTopico(TopicoDTO dto) {
        this.topicoId = dto.id();
        this.nomeTopico = dto.nome();
        this.descricaoTopico = dto.descricao();
        this.ordemTopico = dto.ordem();
    }

    public void excluirTopico(Long topicoId) {
        try {
            topicoService.excluir(topicoId);
            topicosSelecionados = topicoService.listarPorDisciplina(id);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Tópico excluído com sucesso"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao excluir tópico", e.getMessage()));
        }
    }

    // Getters and Setters
    public List<DisciplinaDTO> getDisciplinas() { return disciplinas; }
    public DisciplinaDTO getSelecionada() { return selecionada; }
    public void setSelecionada(DisciplinaDTO selecionada) { this.selecionada = selecionada; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public LocalDate getDataProva() { return dataProva; }
    public void setDataProva(LocalDate dataProva) { this.dataProva = dataProva; }
    public String getProfessor() { return professor; }
    public void setProfessor(String professor) { this.professor = professor; }
    public Integer getCreditos() { return creditos; }
    public void setCreditos(Integer creditos) { this.creditos = creditos; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public String getNomeTopico() { return nomeTopico; }
    public void setNomeTopico(String nomeTopico) { this.nomeTopico = nomeTopico; }
    public String getDescricaoTopico() { return descricaoTopico; }
    public void setDescricaoTopico(String descricaoTopico) { this.descricaoTopico = descricaoTopico; }
    public List<TopicoDTO> getTopicosSelecionados() { return topicosSelecionados; }
    public Long getTopicoId() { return topicoId; }
    public void setTopicoId(Long topicoId) { this.topicoId = topicoId; }
    public Integer getOrdemTopico() { return ordemTopico; }
    public void setOrdemTopico(Integer ordemTopico) { this.ordemTopico = ordemTopico; }
}
