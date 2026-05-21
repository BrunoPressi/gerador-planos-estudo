package bruno.pressi.model.dto;

public record TopicoDTO(
    Long id,
    String nome,
    String descricao,
    Integer ordem
) {}
