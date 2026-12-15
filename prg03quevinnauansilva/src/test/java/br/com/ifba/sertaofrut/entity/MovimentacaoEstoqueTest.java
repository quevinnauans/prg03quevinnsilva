package br.com.ifba.sertaofrut.entity;

import br.com.ifba.sertaofrut.enums.TipoMovimentacao;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MovimentacaoEstoqueTest {
    
    private static final LocalDate DATA = LocalDate.of(2026, 1, 15);

    @Test
    public void entradaDeveUsarMetodoHerdadoGetQuantidade() {
        EntradaEstoque entrada = new EntradaEstoque(DATA, 10);
        // getQuantidade() é herdado da classe mae, nao reescrito na filha
        assertEquals(10, entrada.getQuantidade());
    }

    @Test
    public void entradaAplicarNoEstoqueDeveSomar() {
        EntradaEstoque entrada = new EntradaEstoque(DATA, 10);
        assertEquals(30, entrada.aplicarNoEstoque(20));
    }

    @Test
    public void saidaAplicarNoEstoqueDeveSubtrair() {
        SaidaEstoque saida = new SaidaEstoque(DATA, 5);
        assertEquals(15, saida.aplicarNoEstoque(20));
    }

    @Test
    public void entradaEsaidaDevemRetornarTiposDiferentes() {
        EntradaEstoque entrada = new EntradaEstoque(DATA, 10);
        SaidaEstoque saida = new SaidaEstoque(DATA, 5);
        assertEquals(TipoMovimentacao.ENTRADA, entrada.getTipo());
        assertEquals(TipoMovimentacao.SAIDA, saida.getTipo());
    }
}