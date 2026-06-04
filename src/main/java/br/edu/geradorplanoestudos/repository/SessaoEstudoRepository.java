package br.edu.geradorplanoestudos.repository;

import br.edu.geradorplanoestudos.model.entity.SessaoEstudo;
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

    public SessaoEstudo findById(Long sessaoId) {
        return em.find(SessaoEstudo.class, sessaoId);
    }
}