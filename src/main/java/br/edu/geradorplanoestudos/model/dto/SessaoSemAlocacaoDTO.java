package br.edu.geradorplanoestudos.model.dto;

import br.edu.geradorplanoestudos.model.enums.TipoSessao;

/**
 * Representa uma sessão que não pôde ser alocada durante o recálculo do plano,
 * pois não há nenhum dia restante com capacidade suficiente dentro do limite
 * diário configurado pelo usuário.
 */
public record SessaoSemAlocacaoDTO(
        String nomeDisciplina,
        String nomeTopico,
        TipoSessao tipoSessao,
        int duracaoMinutos
) {}
