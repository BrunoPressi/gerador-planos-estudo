package br.edu.geradorplanoestudos.model.dto;

import java.time.LocalDate;
import java.util.List;

public record DisciplinaDTO(
    Long id,
    String nome,
    LocalDate dataProva,
    String professor,
    Integer creditos,
    String curso,
    Long usuarioId,
    List<TopicoDTO> topicos
) {}
