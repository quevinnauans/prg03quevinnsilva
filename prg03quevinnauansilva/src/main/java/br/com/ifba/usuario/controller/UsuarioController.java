
package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.service.UsuarioIService;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

// recebe o pedido da tela e repassa para o service
@Controller
@RequiredArgsConstructor
public class UsuarioController implements UsuarioIController {
    
    private final UsuarioIService service;
    
    @Override
    public Usuario cadastrar(Usuario usuario, String senha){
        return service.cadastrar(usuario, senha);
    }
    
    @Override
    public Optional<Usuario> autenticar(String login, String senha){
        return service.autenticar(login, senha);
    }
    
    @Override
    public boolean existeUsuario(){
        return service.existeUsuario();
    }
}
