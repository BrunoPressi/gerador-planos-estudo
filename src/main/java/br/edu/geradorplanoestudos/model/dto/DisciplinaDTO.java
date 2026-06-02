package br.edu.geradorplanoestudos.model.dto;

import br.edu.geradorplanoestudos.model.entity.Usuario;

import java.time.LocalDate;
import java.util.List;

public record DisciplinaDTO(
    Long id,
    String nome,
    LocalDate dataProva,
    String professor,
    Integer creditos,
    String curso,
    Usuario usuario,
    List<TopicoDTO> topicos
) {}
