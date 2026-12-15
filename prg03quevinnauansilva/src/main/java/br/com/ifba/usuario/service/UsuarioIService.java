
package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.Usuario;
import java.util.Optional;

public interface UsuarioIService {
    
    Usuario cadastrar(Usuario usuario, String senha);
    
    Optional<Usuario> autenticar(String login, String senha);
    
    boolean existeUsuario();
}
