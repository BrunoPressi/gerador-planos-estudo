package br.edu.geradorplanoestudos.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.DayOfWeek;

@Entity
@Table(name = "disponibilidades")
public class Disponibilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "dia_semana", nullable = false)
    private DayOfWeek diaSemana;

    @NotNull
    @Column(name = "horas_disponiveis", nullable = false)
    private Double horasDisponiveis;

    // TODO: Adicionar relacionamento real (@ManyToOne) quando a entidade Usuario for implementada (T006)
    @Column(name = "usuario_id")
    private Long usuarioId;

    public Disponibilidade() {
    }

    public Disponibilidade(DayOfWeek diaSemana, Double horasDisponiveis, Long usuarioId) {
        this.diaSemana = diaSemana;
        this.horasDisponiveis = horasDisponiveis;
        this.usuarioId = usuarioId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(DayOfWeek diaSemana) {
        this.diaSemana = diaSemana;
    }

    public Double getHorasDisponiveis() {
        return horasDisponiveis;
    }

    public void setHorasDisponiveis(Double horasDisponiveis) {
        this.horasDisponiveis = horasDisponiveis;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Disponibilidade that = (Disponibilidade) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
