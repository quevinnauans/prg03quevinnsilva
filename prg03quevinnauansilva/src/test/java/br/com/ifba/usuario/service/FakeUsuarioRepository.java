package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.repository.UsuarioRepository;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// repository de mentira
public class FakeUsuarioRepository {

    private final List<Usuario> usuarios = new ArrayList<>();
    private long proximoId = 1;

    public UsuarioRepository criar() {
        return (UsuarioRepository) Proxy.newProxyInstance(
                UsuarioRepository.class.getClassLoader(),
                new Class<?>[]{UsuarioRepository.class},
                (proxy, metodo, args) -> {
                    if (metodo.getName().equals("equals")) {
                        return proxy == args[0];
                    }
                    return tratar(metodo.getName(), args);
                });
    }

    // responde so aos metodos que o UsuarioService usa
    private Object tratar(String metodo, Object[] args) {
        switch (metodo) {
            case "save":
                return salvar((Usuario) args[0]);
            case "count":
                return (long) usuarios.size();
            case "findByLogin":
                return Optional.ofNullable(buscarPorLogin((String) args[0]));
            case "findSenhaHashByLogin": {
                Usuario usuario = buscarPorLogin((String) args[0]);
                return usuario == null ? Optional.empty() : Optional.of(lerSenha(usuario));
            }
            case "toString":
                return "FakeUsuarioRepository";
            case "hashCode":
                return System.identityHashCode(this);
            default:
                throw new UnsupportedOperationException("O fake nao implementa: " + metodo);
        }
    }

    private Usuario salvar(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(proximoId++);
        }
        usuarios.add(usuario);
        return usuario;
    }

    private Usuario buscarPorLogin(String login) {
        for (Usuario u : usuarios) {
            if (u.getLogin().equals(login)) {
                return u;
            }
        }
        return null;
    }

    // o Usuario nao tem getSenha (removido no code review), entao o fake le o campo por reflexao
    private String lerSenha(Usuario usuario) {
        try {
            Field campo = Usuario.class.getDeclaredField("senha");
            campo.setAccessible(true);
            return (String) campo.get(usuario);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Nao foi possivel ler a senha do usuario", e);
        }
    }
}