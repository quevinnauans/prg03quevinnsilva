package br.com.ifba.sertaofrut.entity;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorEstoqueTest {
    
    private static final LocalDate DATA = LocalDate.of(2026, 1, 15);

    @Test
    public void processarMovimentacao_comEntrada_deveSomarAoEstoque() {
        MovimentacaoEstoque movimentacao = new EntradaEstoque(DATA, 10);
        assertEquals(30, GerenciadorEstoque.processarMovimentacao(movimentacao, 20));
    }

    @Test
    public void processarMovimentacao_comSaida_deveSubtrairDoEstoque() {
        MovimentacaoEstoque movimentacao = new SaidaEstoque(DATA, 5);
        assertEquals(15, GerenciadorEstoque.processarMovimentacao(movimentacao, 20));
    }
}