package br.edu.geradorplanoestudos.repository;

import br.edu.geradorplanoestudos.model.entity.PlanoEstudo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class PlanoEstudoRepository {

    @Inject
    EntityManager em;

    public void persist(PlanoEstudo plano) {
        em.persist(plano);
    }

    public PlanoEstudo findById(Long id) {
        return em.find(PlanoEstudo.class, id);
    }

    public List<PlanoEstudo> findByUsuarioId(Long usuarioId) {
        return em.createQuery("SELECT p FROM PlanoEstudo p WHERE p.usuarioId = :usuarioId OR (p.usuarioId IS NULL AND :usuarioId IS NULL)", PlanoEstudo.class)
                 .setParameter("usuarioId", usuarioId)
                 .getResultList();
    }

    public void delete(PlanoEstudo plano) {
        em.remove(em.contains(plano) ? plano : em.merge(plano));
        em.flush();
    }

    public PlanoEstudo update(PlanoEstudo plano) {
        return em.merge(plano);
    }
}
