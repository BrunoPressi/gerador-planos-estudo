package br.edu.geradorplanoestudos.model.dto;

import java.util.List;

/**
 * Resultado devolvido após o recálculo de um plano de estudos.
 * Contém o plano atualizado (somente as sessões que foram realocadas com
 * sucesso) e a lista de sessões que não puderam ser encaixadas em nenhum
 * dia restante sem ultrapassar o limite diário do usuário.
 */
public record RecalculoResultadoDTO(
    PlanoEstudoDTO planoEstudoAtualizado,
    int totalSessoesSemAlocacao,
    List<SessaoSemAlocacaoDTO> sessaoSemAlocacaoList
) {
    public boolean possuiSessaoSemAlocacao() {
        return totalSessoesSemAlocacao > 0;
    }
}
