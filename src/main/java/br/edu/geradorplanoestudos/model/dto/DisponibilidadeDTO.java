package br.edu.geradorplanoestudos.model.dto;

import java.time.DayOfWeek;

public record DisponibilidadeDTO(
    Long id,
    DayOfWeek diaSemana,
    Double horasDisponiveis,
    Long usuarioId
) {}
