package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.entity.Usuario;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;

@RequestScoped
public class LoginService {

    @Inject
    SecurityIdentity identity;

    @Inject
    UsuarioService service;

    public Usuario getUsuarioLogado(){
        return service.findByEmail(identity.getPrincipal().getName());
    }

}
