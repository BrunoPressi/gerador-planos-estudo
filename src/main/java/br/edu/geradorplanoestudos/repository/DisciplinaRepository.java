package br.edu.geradorplanoestudos.repository;

import br.edu.geradorplanoestudos.model.entity.Disciplina;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class DisciplinaRepository {

    @Inject
    EntityManager em;

    public void persist(Disciplina disciplina) {
        em.persist(disciplina);
    }

    public Disciplina findById(Long disciplinaId, Long usuarioId) {
        return (Disciplina) em.createQuery("SELECT d from Disciplina d WHERE d.id = :disciplinaId AND d.usuario.id = :usuarioId")
                .setParameter("disciplinaId", disciplinaId)
                .setParameter("usuarioId", usuarioId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<Disciplina> listAllByUserId(Long id) {
        return em.createQuery("SELECT d FROM Disciplina d WHERE d.usuario.id = :id", Disciplina.class)
                .setParameter("id", id)
                .getResultList();
    }

    public void delete(Disciplina disciplina) {
        em.remove(em.contains(disciplina) ? disciplina : em.merge(disciplina));
        em.flush();
    }

    public Disciplina update(Disciplina disciplina) {
        return em.merge(disciplina);
    }
}
