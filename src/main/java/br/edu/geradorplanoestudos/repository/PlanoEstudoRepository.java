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

    public PlanoEstudo findById(Long planoId, Long usuarioId) {
        return (PlanoEstudo) em.createQuery("SELECT p from PlanoEstudo p WHERE p.id = :planoId AND p.usuario.id = :usuarioId")
                .setParameter("planoId", planoId)
                .setParameter("usuarioId", usuarioId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<PlanoEstudo> findByUsuarioId(Long usuarioId) {
        return em.createQuery("SELECT p FROM PlanoEstudo p WHERE p.usuario.id = :usuarioId", PlanoEstudo.class)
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
