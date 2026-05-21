package bruno.pressi.repository;

import bruno.pressi.model.entity.Disciplina;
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
        List<Disciplina> list = em.createQuery("SELECT d FROM Disciplina d WHERE d.id = :id", Disciplina.class)
                .setParameter("id", id)
                .getResultList();
        return list.isEmpty() ? null : list.get(0);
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
