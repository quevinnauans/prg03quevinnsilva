
package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    boolean existsByLogin(String login);
    
    boolean existsByCpf(String cpf);
    
    Optional<Usuario> findByLogin(String login);
}
