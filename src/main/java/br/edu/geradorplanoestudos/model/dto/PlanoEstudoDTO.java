package br.edu.geradorplanoestudos.model.dto;

import java.time.LocalDate;
import java.util.List;

public record PlanoEstudoDTO(
    Long id,
    String nome,
    LocalDate dataInicio,
    Boolean ativo,
    Double porcentagemConclusao,
    Long usuarioId,
    List<SessaoEstudoDTO> sessoes,
    List<DisciplinaDTO> disciplinas
) {}
