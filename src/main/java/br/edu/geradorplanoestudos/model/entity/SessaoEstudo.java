package br.edu.geradorplanoestudos.model.entity;

import br.edu.geradorplanoestudos.model.enums.StatusSessao;
import br.edu.geradorplanoestudos.model.enums.TipoSessao;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "sessoes_estudo")
public class SessaoEstudo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "data_agendada", nullable = false)
    private LocalDate dataAgendada;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusSessao status = StatusSessao.PENDENTE;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoSessao tipo;

    @NotNull
    @Column(name = "duracao_minutos", nullable = false)
    private Integer duracaoMinutos;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topico_id", nullable = false)
    private Topico topico;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plano_id", nullable = false)
    private PlanoEstudo plano;

    public SessaoEstudo() {}

    public SessaoEstudo(LocalDate dataAgendada, TipoSessao tipo, Integer duracaoMinutos, Topico topico, PlanoEstudo plano) {
        this.dataAgendada = dataAgendada;
        this.tipo = tipo;
        this.duracaoMinutos = duracaoMinutos;
        this.topico = topico;
        this.plano = plano;
        this.status = StatusSessao.PENDENTE;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDataAgendada() { return dataAgendada; }
    public void setDataAgendada(LocalDate dataAgendada) { this.dataAgendada = dataAgendada; }
    public StatusSessao getStatus() { return status; }
    public void setStatus(StatusSessao status) { this.status = status; }
    public TipoSessao getTipo() { return tipo; }
    public void setTipo(TipoSessao tipo) { this.tipo = tipo; }
    public Integer getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(Integer duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }
    public Topico getTopico() { return topico; }
    public void setTopico(Topico topico) { this.topico = topico; }
    public PlanoEstudo getPlano() { return plano; }
    public void setPlano(PlanoEstudo plano) { this.plano = plano; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SessaoEstudo that = (SessaoEstudo) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
