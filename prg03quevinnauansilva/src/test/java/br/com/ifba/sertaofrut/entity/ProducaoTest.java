package br.com.ifba.sertaofrut.entity;

import br.com.ifba.sertaofrut.enums.StatusProducao;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProducaoTest {

    @Test
    public void producaoRecemCriadaDeveNascerComStatusEmAndamento() {
        Producao producao = new Producao();
        assertEquals(StatusProducao.EM_ANDAMENTO, producao.getStatus());
    }

    @Test
    public void getProdutoDeveRetornarObjetoRelacionado() {
        Produto produto = new Produto(1, "Polpa de Manga", 1.30);
        Producao producao = new Producao(LocalDate.of(2026, 9, 1), "Manga", 20, produto);
        assertEquals(produto, producao.getProduto());
    }
}