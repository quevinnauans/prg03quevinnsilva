package br.com.ifba.sertaofrut.entity;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {
    
    private static final LocalDate DATA = LocalDate.of(2026, 1, 15);

    @Test
    public void adicionaMovimentacaoDeveAumentarTamanhoDaLista() {
        Produto produto = new Produto(1, "Polpa de Manga", 1.30);
        
        produto.adicionaMovimentacao(new EntradaEstoque(DATA, 10));
        
        assertEquals(1, produto.getMovimentacoes().size());
    }
}