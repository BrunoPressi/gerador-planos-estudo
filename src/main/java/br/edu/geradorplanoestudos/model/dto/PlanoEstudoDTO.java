package br.edu.geradorplanoestudos.model.dto;

import br.edu.geradorplanoestudos.model.entity.Usuario;

import java.time.LocalDate;
import java.util.List;

public record PlanoEstudoDTO(
    Long id,
    String nome,
    LocalDate dataInicio,
    Boolean ativo,
    Double porcentagemConclusao,
    Usuario usuario,
    List<SessaoEstudoDTO> sessoes,
    List<DisciplinaDTO> disciplinas
) {}
