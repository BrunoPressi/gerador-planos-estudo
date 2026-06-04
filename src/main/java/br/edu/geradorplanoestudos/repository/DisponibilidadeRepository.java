package br.edu.geradorplanoestudos.repository;

import br.edu.geradorplanoestudos.model.entity.Disponibilidade;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.time.DayOfWeek;
import java.util.List;

@ApplicationScoped
public class DisponibilidadeRepository {

    @Inject
    EntityManager em;

    public void persist(Disponibilidade disponibilidade) {
        em.persist(disponibilidade);
    }

    public Disponibilidade findById(Long disponibilidadeId, Long usuarioId) {
        return (Disponibilidade) em.createQuery("SELECT d FROM Disponibilidade d WHERE d.id = :disponibilidadeId AND d.usuario.id = :usuarioId")
                .setParameter("disponibilidadeId", disponibilidadeId)
                .setParameter("usuarioId", usuarioId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<Disponibilidade> findByUsuarioId(Long usuarioId) {
        return em.createQuery("SELECT d FROM Disponibilidade d WHERE d.usuario.id = :usuarioId", Disponibilidade.class)
                 .setParameter("usuarioId", usuarioId)
                 .getResultList();
    }
    
    public List<Disponibilidade> listAll(Long usuarioId) {
        return em.createQuery("SELECT d FROM Disponibilidade d WHERE d.usuario.id = :usuarioId", Disponibilidade.class)
                .setParameter("usuarioId", usuarioId)
                .getResultList();
    }

    public void delete(Disponibilidade disponibilidade) {
        em.remove(em.contains(disponibilidade) ? disponibilidade : em.merge(disponibilidade));
        em.flush();
    }

    public Disponibilidade update(Disponibilidade disponibilidade) {
        return em.merge(disponibilidade);
    }
}
