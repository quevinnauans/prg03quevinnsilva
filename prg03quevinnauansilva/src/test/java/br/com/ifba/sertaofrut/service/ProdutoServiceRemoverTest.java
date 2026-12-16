package br.com.ifba.sertaofrut.service;

import br.com.ifba.sertaofrut.entity.Produto;
import br.com.ifba.sertaofrut.exception.ProdutoInvalidoException;
import br.com.ifba.sertaofrut.repository.ProdutoRepository;
import java.lang.reflect.Proxy;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoServiceRemoverTest {

    @Test
    void delete_quandoOBancoRecusaPorChaveEstrangeira_deveLancarProdutoInvalidoException() {
        // repository que simula o banco recusando a remocao
        ProdutoRepository repositorioQueRecusa = (ProdutoRepository) Proxy.newProxyInstance(
                ProdutoRepository.class.getClassLoader(),
                new Class<?>[]{ProdutoRepository.class},
                (proxy, metodo, args) -> {
                    if (metodo.getName().equals("delete")) {
                        throw new DataIntegrityViolationException("chave estrangeira");
                    }
                    throw new UnsupportedOperationException(metodo.getName());
                });
        ProdutoService service = new ProdutoService(repositorioQueRecusa);

        assertThrows(ProdutoInvalidoException.class,
                () -> service.delete(new Produto(1, "Polpa de Manga", 6.0)));
    }
}