package br.com.ifba.usuario.repositorio;

import br.com.ifba.usuario.entity.Usuario;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RepositorioUsuarioEmMemoriaTest {

    @Test
    public void cadastrar_deveAparecerEmListarTodos() {
        RepositorioUsuarioEmMemoria repositorio = new RepositorioUsuarioEmMemoria();
        Usuario usuario = new Usuario("Quevin", "11111111111", "quevin.silva", "senha123");
        repositorio.cadastrar(usuario);
        assertTrue(repositorio.listarTodos().contains(usuario));
    }

    @Test
    public void buscarPorLogin_comDoisUsuarios_deveDevolverOCorreto() {
        RepositorioUsuarioEmMemoria repositorio = new RepositorioUsuarioEmMemoria();
        Usuario quevin = new Usuario("Quevin", "11111111111", "quevin.silva", "senha123");
        Usuario maria = new Usuario("Maria", "22222222222", "maria.souza", "senha456");
        repositorio.cadastrar(quevin);
        repositorio.cadastrar(maria);
        assertEquals(maria, repositorio.buscarPorLogin("maria.souza"));
    }

    @Test
    public void buscarPorLogin_comLoginInexistente_deveDevolverNull() {
        RepositorioUsuarioEmMemoria repositorio = new RepositorioUsuarioEmMemoria();
        assertNull(repositorio.buscarPorLogin("naoexiste"));
    }
    
    @Test
    public void buscarPorLogin_comUsuarioCadastrado_deveAutenticarComSenhaCorreta() {
        RepositorioUsuarioEmMemoria repositorio = new RepositorioUsuarioEmMemoria();
        repositorio.cadastrar(new Usuario("Quevin", "11111111111", "quevin.silva", "senha123"));
        assertTrue(repositorio.buscarPorLogin("quevin.silva").autenticar("quevin.silva", "senha123"));
    }

    @Test
    public void buscarPorLogin_comSenhaErrada_naoDeveAutenticar() {
        RepositorioUsuarioEmMemoria repositorio = new RepositorioUsuarioEmMemoria();
        repositorio.cadastrar(new Usuario("Quevin", "11111111111", "quevin.silva", "senha123"));
        assertFalse(repositorio.buscarPorLogin("quevin.silva").autenticar("quevin.silva", "errada"));
    }

    @Test
    public void equals_doisObjetosDiferentesComMesmoLogin_devemSerIguaisParaALista() {
        Usuario u1 = new Usuario("Quevin", "11111111111", "quevin.silva", "senha123");
        Usuario u2 = new Usuario("Quevin Nauan", "22222222222", "quevin.silva", "outraSenha");
        assertEquals(u1, u2);
    }
}