package br.edu.geradorplanoestudos.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "planos_estudo")
public class PlanoEstudo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    @NotNull
    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;

    @Column(nullable = false)
    private Boolean ativo = true;

    @Column(name = "porcentagem_conclusao", nullable = false)
    private Double porcentagemConclusao = 0.0;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    // TODO: Adicionar relacionamento real (@ManyToOne) quando a entidade Usuario for implementada
    @Column(name = "usuario_id")
    private Long usuarioId;

    @OneToMany(mappedBy = "plano", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SessaoEstudo> sessoes = new ArrayList<>();

    @ManyToMany
    @JoinTable(
        name = "planos_estudo_disciplinas",
        joinColumns = @JoinColumn(name = "plano_id"),
        inverseJoinColumns = @JoinColumn(name = "disciplina_id")
    )
    private List<Disciplina> disciplinas = new ArrayList<>();

    public PlanoEstudo() {}

    public PlanoEstudo(String nome, LocalDate dataInicio, Long usuarioId) {
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.usuarioId = usuarioId;
    }

    @PrePersist
    protected void onCreate() {
        dataCriacao = LocalDateTime.now();
        if (ativo == null) ativo = true;
        if (porcentagemConclusao == null) porcentagemConclusao = 0.0;
    }

    @PreUpdate
    protected void onUpdate() {
        dataAtualizacao = LocalDateTime.now();
    }

    // Adiciona e remove sessões garantindo sincronia bidirecional
    public void addSessao(SessaoEstudo sessao) {
        sessoes.add(sessao);
        sessao.setPlano(this);
    }

    public void removeSessao(SessaoEstudo sessao) {
        sessoes.remove(sessao);
        sessao.setPlano(null);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
    public Double getPorcentagemConclusao() { return porcentagemConclusao; }
    public void setPorcentagemConclusao(Double porcentagemConclusao) { this.porcentagemConclusao = porcentagemConclusao; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public List<SessaoEstudo> getSessoes() { return sessoes; }
    public void setSessoes(List<SessaoEstudo> sessoes) { this.sessoes = sessoes; }
    public List<Disciplina> getDisciplinas() { return disciplinas; }
    public void setDisciplinas(List<Disciplina> disciplinas) { this.disciplinas = disciplinas; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlanoEstudo that = (PlanoEstudo) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
