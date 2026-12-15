
package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    boolean existsByLogin(String login);
    
    boolean existsByCpf(String cpf);
    
    Optional<Usuario> findByLogin(String login);
    
    @Query("select u.senha from Usuario u where u.login = :login")
    Optional<String> findSenhaHashByLogin(@Param("login") String login);
}
