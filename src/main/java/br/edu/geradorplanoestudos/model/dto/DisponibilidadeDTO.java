package br.edu.geradorplanoestudos.model.dto;

import br.edu.geradorplanoestudos.model.entity.Usuario;

import java.time.DayOfWeek;

public record DisponibilidadeDTO(
    Long id,
    DayOfWeek diaSemana,
    Double horasDisponiveis,
    Usuario usuario
) {}
