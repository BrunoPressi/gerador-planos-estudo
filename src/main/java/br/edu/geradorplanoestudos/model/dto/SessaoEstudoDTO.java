package br.edu.geradorplanoestudos.model.dto;

import br.edu.geradorplanoestudos.model.enums.StatusSessao;
import br.edu.geradorplanoestudos.model.enums.TipoSessao;
import java.time.LocalDate;

public record SessaoEstudoDTO(
    Long id,
    LocalDate dataAgendada,
    StatusSessao status,
    TipoSessao tipo,
    Integer duracaoMinutos,
    TopicoDTO topico,
    Long planoId
) {}
