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

    public Disciplina findById(Long id) {
        return em.find(Disciplina.class, id);
    }

    public List<Disciplina> listAll() {
        return em.createQuery("SELECT d FROM Disciplina d", Disciplina.class).getResultList();
    }

    public void delete(Disciplina disciplina) {
        em.remove(em.contains(disciplina) ? disciplina : em.merge(disciplina));
        em.flush();
    }

    public Disciplina update(Disciplina disciplina) {
        return em.merge(disciplina);
    }
}
