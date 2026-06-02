package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UsuarioService {

    @Inject
    UsuarioRepository repository;

    @Transactional
    public Usuario findByEmail(String email) {
        return repository.findByEmail(email);
    }

}
