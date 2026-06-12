package br.edu.geradorplanoestudos.repository;

import br.edu.geradorplanoestudos.model.entity.Disciplina;
import br.edu.geradorplanoestudos.model.entity.SessaoEstudo;
import br.edu.geradorplanoestudos.model.enums.StatusSessao;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class SessaoEstudoRepository {

    @Inject
    EntityManager em;

    public List<SessaoEstudo> findByDataAgendadaAndUsuarioId(LocalDate dataAgendada, Long usuarioId) {
        String jpql = "SELECT s FROM SessaoEstudo s " +
                      "JOIN FETCH s.topico t " +
                      "JOIN FETCH t.disciplina d " +
                      "JOIN s.plano p " +
                      "WHERE s.dataAgendada = :dataAgendada " +
                      "AND p.usuario.id = :usuarioId " +
                      "ORDER BY t.ordem ASC, s.id ASC";
                      
        return em.createQuery(jpql, SessaoEstudo.class)
                 .setParameter("dataAgendada", dataAgendada)
                 .setParameter("usuarioId", usuarioId)
                 .getResultList();
    }

    public List<SessaoEstudo> findAllByUsuarioId(Long usuarioId) {
        String jpql = "SELECT s FROM SessaoEstudo s " +
                      "JOIN FETCH s.topico t " +
                      "JOIN FETCH t.disciplina d " +
                      "JOIN s.plano p " +
                      "WHERE p.usuario.id = :usuarioId " +
                      "ORDER BY s.dataAgendada ASC, t.ordem ASC, s.id ASC";
                      
        return em.createQuery(jpql, SessaoEstudo.class)
                 .setParameter("usuarioId", usuarioId)
                 .getResultList();
    }

    public SessaoEstudo findById(Long sessaoId, Long usuarioId) {
        return (SessaoEstudo) em.createQuery("SELECT s FROM SessaoEstudo s WHERE s.id = :sessaoId AND s.plano.usuario.id = :usuarioId")
                .setParameter("sessaoId", sessaoId)
                .setParameter("usuarioId", usuarioId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public SessaoEstudo update(SessaoEstudo sessaoEstudo) {
        return em.merge(sessaoEstudo);
    }

    public long countByDisciplina(Disciplina disciplina) {
        String jpql = "SELECT COUNT(s) FROM SessaoEstudo s WHERE s.topico.disciplina = :disciplina";
        return em.createQuery(jpql, Long.class)
                .setParameter("disciplina", disciplina)
                .getSingleResult();
    }

    public long countByDisciplinaAndStatus(Disciplina disciplina, StatusSessao status) {
        String jpql = "SELECT COUNT(s) FROM SessaoEstudo s WHERE s.topico.disciplina = :disciplina AND s.status = :status";
        return em.createQuery(jpql, Long.class)
                .setParameter("disciplina", disciplina)
                .setParameter("status", status)
                .getSingleResult();
    }

    public List<LocalDate> findDistinctConcludedDatesByUsuario(Long usuarioId) {
        String jpql = "SELECT DISTINCT s.dataAgendada FROM SessaoEstudo s " +
                "WHERE s.plano.usuario.id = :usuarioId AND s.status = :status " +
                "ORDER BY s.dataAgendada DESC";
        return em.createQuery(jpql, LocalDate.class)
                .setParameter("usuarioId", usuarioId)
                .setParameter("status", StatusSessao.CONCLUIDA)
                .getResultList();
    }

    public void deleteBySessoes(List<SessaoEstudo> sessoes) {
        if (sessoes == null || sessoes.isEmpty()) {
            return;
        }
        em.createQuery("DELETE FROM SessaoEstudo s WHERE s IN :sessoes")
          .setParameter("sessoes", sessoes)
          .executeUpdate();
    }
}