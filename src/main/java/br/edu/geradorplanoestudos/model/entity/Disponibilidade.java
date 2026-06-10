package br.edu.geradorplanoestudos.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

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
    @DecimalMin(value = "1.0", message = "O valor mínimo de horas é 1.0")
    @DecimalMax(value = "24.0", message = "O valor máximo de horas é 24.0")
    @Column(name = "horas_disponiveis", nullable = false)
    private Double horasDisponiveis;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public Disponibilidade() {
    }

    public Disponibilidade(DayOfWeek diaSemana, Double horasDisponiveis, Usuario usuario) {
        this.diaSemana = diaSemana;
        this.horasDisponiveis = horasDisponiveis;
        this.usuario = usuario;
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

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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
