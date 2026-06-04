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

    public Topico findById(Long topicoId, Long usuarioId) {
        return (Topico) em.createQuery("SELECT t from Topico t JOIN FETCH t.disciplina WHERE t.id = :topicoId AND t.disciplina.usuario.id = :usuarioId")
                .setParameter("topicoId", topicoId)
                .setParameter("usuarioId", usuarioId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<Topico> findByDisciplina(Long disciplinaId, Long usuarioId) {
        return em.createQuery("SELECT t FROM Topico t JOIN FETCH t.disciplina WHERE t.disciplina.id = :disciplinaId AND t.disciplina.usuario.id = :usuarioId ORDER BY t.ordem", Topico.class)
                .setParameter("disciplinaId", disciplinaId)
                .setParameter("usuarioId", usuarioId)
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
