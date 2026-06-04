package br.edu.geradorplanoestudos.model.dto;

import br.edu.geradorplanoestudos.model.entity.Disciplina;

public record PorcentagemDTO(
        Double porcentagem,
        PlanoEstudoDTO planoEstudo
) {}
