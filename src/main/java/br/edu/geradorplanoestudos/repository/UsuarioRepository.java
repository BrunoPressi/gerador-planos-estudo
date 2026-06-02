package br.edu.geradorplanoestudos.repository;

import br.edu.geradorplanoestudos.model.entity.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class UsuarioRepository {

    @Inject
    EntityManager em;

    public Usuario findByEmail(String email) {
        return (Usuario) em.createQuery("SELECT u from Usuario u WHERE u.email = :email").
                setParameter("email", email).getSingleResult();
    }

}
