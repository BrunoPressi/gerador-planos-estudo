package br.edu.geradorplanoestudos.model.dto;

public record TopicoDTO(
    Long id,
    String nome,
    String descricao,
    Integer ordem,
    String disciplinaNome
) {}
