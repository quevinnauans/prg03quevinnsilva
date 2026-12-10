package br.com.ifba.usuario.service;

import br.com.ifba.infrastructure.exception.FalhaDePersistenciaException;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioInvalidoException;
import br.com.ifba.usuario.repository.UsuarioRepository;
import br.com.ifba.usuario.validar.ValidadorUsuario;
import java.util.Optional;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Usuario cadastrar(Usuario usuario, String senha) {
        validar(usuario, senha);
        return executar("cadastrar usuario", () -> {
            // regra: o sistema tem um unico usuario (o Gestor)
            if (repository.count() > 0) {
                throw new UsuarioInvalidoException("Já existe um usuário cadastrado no sistema.");
            }
            usuario.setLogin(usuario.getLogin().trim());
            usuario.setCpf(usuario.getCpf().replaceAll("[^0-9]", ""));   
            usuario.setSenha(passwordEncoder.encode(senha));             
            Usuario salvo = repository.save(usuario);
            log.info("Usuario cadastrado: login={}", salvo.getLogin());
            return salvo;
        });
    }

    @Override
    public Optional<Usuario> autenticar(String login, String senha) {
        if (!ValidadorUsuario.camposPreenchidos(login, senha)) {
            return Optional.empty();
        }
        return executar("autenticar usuario", () -> {
            String loginLimpo = login.trim();
            boolean senhaConfere = repository.findSenhaHashByLogin(loginLimpo)
                    .map(hash -> passwordEncoder.matches(senha, hash))
                    .orElse(false);
            if (!senhaConfere) {
                log.warn("Falha de autenticacao: login={}", loginLimpo);
                return Optional.<Usuario>empty();
            }
            log.info("Usuario autenticado: login={}", loginLimpo);
            return repository.findByLogin(loginLimpo);
        });
    }

    @Override
    public boolean existeUsuario() {
        return executar("verificar usuarios cadastrados", () -> repository.count() > 0);
    }

    // a validacao roda ANTES do hash: depois do BCrypt a senha sempre pareceria forte
    private void validar(Usuario usuario, String senha) {
        if (!ValidadorUsuario.camposPreenchidos(
                usuario.getNome(), usuario.getCpf(), usuario.getLogin(), senha)) {
            throw new UsuarioInvalidoException("Preencha nome, CPF, login e senha.");
        }
        if (!ValidadorUsuario.cpfContemOnzeDigitos(usuario.getCpf())) {
            throw new UsuarioInvalidoException("O CPF deve ter 11 dígitos.");
        }
        if (!ValidadorUsuario.senhaForte(senha)) {
            throw new UsuarioInvalidoException("A senha deve ter pelo menos 8 caracteres.");
        }
        if (ValidadorUsuario.contemPalavraProibida(senha)
                || ValidadorUsuario.contemPalavraProibida(usuario.getLogin())) {
            throw new UsuarioInvalidoException("Login ou senha contém uma palavra proibida.");
        }
    }

    private <T> T executar(String operacao, Supplier<T> acao) {
        try {
            return acao.get();
        } catch (DataAccessException e) {
            log.error("Falha ao {}", operacao, e);
            throw new FalhaDePersistenciaException(operacao, e);
        }
    }
}