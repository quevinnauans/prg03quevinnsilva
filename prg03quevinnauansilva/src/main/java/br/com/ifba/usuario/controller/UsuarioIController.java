
package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.Usuario;
import java.util.Optional;

public interface UsuarioIController {
    
    Usuario cadastrar(Usuario usuario, String senha);
    
    Optional<Usuario> autenticar(String login, String senha);
    
    boolean existeUsuario();
}
