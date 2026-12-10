package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(properties = {
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.flyway.enabled=false"
})
class UsuarioRepositoryTest {

    private final UsuarioRepository repository;

    @Autowired
    UsuarioRepositoryTest(UsuarioRepository repository) {
        this.repository = repository;
    }

    private Usuario novoUsuario(String login, String cpf) {
        return new Usuario("Gestor", cpf, login, "hash-qualquer");
    }

    @Test
    void existsByLogin_comLoginExistente_deveRetornarTrue() {
        repository.save(novoUsuario("gestor", "12345678900"));

        assertTrue(repository.existsByLogin("gestor"));
        assertFalse(repository.existsByLogin("outro"));
    }

    @Test
    void existsByCpf_comCpfExistente_deveRetornarTrue() {
        repository.save(novoUsuario("gestor", "12345678900"));

        assertTrue(repository.existsByCpf("12345678900"));
        assertFalse(repository.existsByCpf("00000000000"));
    }

    @Test
    void findByLogin_deveRetornarOUsuarioCertoOuVazio() {
        repository.save(novoUsuario("gestor", "12345678900"));

        assertTrue(repository.findByLogin("gestor").isPresent());
        assertTrue(repository.findByLogin("nao-existe").isEmpty());
    }

    @Test
    void save_comLoginDuplicado_deveSerRejeitadoPeloBanco() {
        repository.saveAndFlush(novoUsuario("gestor", "12345678900"));

        assertThrows(DataIntegrityViolationException.class,
            () -> repository.saveAndFlush(novoUsuario("gestor", "11111111111")));
    }

    @Test
    void save_comCpfDuplicado_deveSerRejeitadoPeloBanco() {
        repository.saveAndFlush(novoUsuario("gestor", "12345678900"));

        assertThrows(DataIntegrityViolationException.class,
            () -> repository.saveAndFlush(novoUsuario("outro", "12345678900")));
    }
    
    @Test
    void findSenhaHashByLogin_deveRetornarOHashDoLoginOuVazio() {
        repository.save(novoUsuario("gestor", "12345678900"));

        assertEquals("hash-qualquer", repository.findSenhaHashByLogin("gestor").orElseThrow());
        assertTrue(repository.findSenhaHashByLogin("outro").isEmpty());
    }
}