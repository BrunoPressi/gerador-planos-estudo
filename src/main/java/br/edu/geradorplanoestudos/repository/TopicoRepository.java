package br.edu.geradorplanoestudos.repository;

import br.edu.geradorplanoestudos.model.entity.Topico;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class TopicoRepository {

    @Inject
    EntityManager em;

    public void persist(Topico topico) {
        em.persist(topico);
    }

    public Topico findById(Long id) {
        return em.find(Topico.class, id);
    }

    public List<Topico> findByDisciplina(Long disciplinaId) {
        return em.createQuery("SELECT t FROM Topico t JOIN FETCH t.disciplina WHERE t.disciplina.id = :disciplinaId ORDER BY t.ordem", Topico.class)
                .setParameter("disciplinaId", disciplinaId)
                .getResultList();
    }

    public void delete(Topico topico) {
        em.remove(em.contains(topico) ? topico : em.merge(topico));
        em.flush();
    }

    public Topico update(Topico topico) {
        return em.merge(topico);
    }
}
