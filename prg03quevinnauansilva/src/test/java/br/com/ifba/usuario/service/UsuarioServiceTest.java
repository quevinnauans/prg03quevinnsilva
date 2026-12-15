package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioInvalidoException;
import br.com.ifba.usuario.repository.UsuarioRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioServiceTest {

    private static final String SENHA_VALIDA = "Polpa#Fruta9";

    private UsuarioRepository repository;
    private PasswordEncoder encoder;
    private UsuarioService service;

    @BeforeEach
    void preparar() {
        repository = new FakeUsuarioRepository().criar();
        encoder = new BCryptPasswordEncoder();
        service = new UsuarioService(repository, encoder);
    }

    // a senha do construtor e ignorada: o service recebe a senha em separado
    private Usuario gestorValido() {
        return new Usuario("Quevin", "123.456.789-00", "gestor", "ignorada");
    }

    @Test
    void cadastrar_comDadosValidos_deveSalvarComCpfSoComDigitosEHash() {
        Usuario salvo = service.cadastrar(gestorValido(), SENHA_VALIDA);

        assertNotNull(salvo.getId());
        assertEquals("12345678900", salvo.getCpf());
        String hash = repository.findSenhaHashByLogin("gestor").orElseThrow();
        assertNotEquals(SENHA_VALIDA, hash);
        assertTrue(encoder.matches(SENHA_VALIDA, hash));
    }

    @Test
    void cadastrar_quandoJaExisteUsuario_deveLancarExcecao() {
        service.cadastrar(gestorValido(), SENHA_VALIDA);

        Usuario outro = new Usuario("Outro", "987.654.321-00", "outro", "ignorada");

        assertThrows(UsuarioInvalidoException.class,
                () -> service.cadastrar(outro, SENHA_VALIDA));
        assertEquals(1, repository.count());
    }

    @Test
    void cadastrar_comCampoVazio_deveLancarExcecaoENaoSalvar() {
        Usuario semNome = new Usuario("  ", "123.456.789-00", "gestor", "ignorada");

        assertThrows(UsuarioInvalidoException.class,
                () -> service.cadastrar(semNome, SENHA_VALIDA));
        assertFalse(service.existeUsuario());
    }

    @Test
    void cadastrar_comCpfInvalido_deveLancarExcecao() {
        Usuario cpfCurto = new Usuario("Quevin", "123.456", "gestor", "ignorada");

        assertThrows(UsuarioInvalidoException.class,
                () -> service.cadastrar(cpfCurto, SENHA_VALIDA));
    }

    @Test
    void cadastrar_comSenhaCurta_deveLancarExcecao() {
        assertThrows(UsuarioInvalidoException.class,
                () -> service.cadastrar(gestorValido(), "Ab#1"));
    }

    @Test
    void cadastrar_comSenhaComPalavraProibida_deveLancarExcecao() {
        assertThrows(UsuarioInvalidoException.class,
                () -> service.cadastrar(gestorValido(), "abcdefgh1234"));
    }

    @Test
    void cadastrar_comLoginProibido_deveLancarExcecao() {
        Usuario loginAdmin = new Usuario("Quevin", "123.456.789-00", "admin", "ignorada");

        assertThrows(UsuarioInvalidoException.class,
                () -> service.cadastrar(loginAdmin, SENHA_VALIDA));
    }

    @Test
    void autenticar_comCredenciaisCorretas_deveRetornarOUsuario() {
        service.cadastrar(gestorValido(), SENHA_VALIDA);

        Optional<Usuario> resultado = service.autenticar("gestor", SENHA_VALIDA);

        assertTrue(resultado.isPresent());
        assertEquals("gestor", resultado.get().getLogin());
    }

    @Test
    void autenticar_comSenhaErrada_deveRetornarVazio() {
        service.cadastrar(gestorValido(), SENHA_VALIDA);

        assertTrue(service.autenticar("gestor", "SenhaErrada#9").isEmpty());
    }

    @Test
    void autenticar_comLoginInexistente_deveRetornarVazio() {
        assertTrue(service.autenticar("ninguem", SENHA_VALIDA).isEmpty());
    }

    @Test
    void autenticar_comCamposVazios_deveRetornarVazio() {
        assertTrue(service.autenticar("", SENHA_VALIDA).isEmpty());
        assertTrue(service.autenticar("gestor", null).isEmpty());
    }

    @Test
    void existeUsuario_deveRefletirOEstadoDoRepositorio() {
        assertFalse(service.existeUsuario());

        service.cadastrar(gestorValido(), SENHA_VALIDA);

        assertTrue(service.existeUsuario());
    }
}