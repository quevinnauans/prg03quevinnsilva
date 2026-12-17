package br.com.ifba.sertaofrut.service;

import br.com.ifba.sertaofrut.entity.EntradaEstoque;
import br.com.ifba.sertaofrut.entity.MovimentacaoEstoque;
import br.com.ifba.sertaofrut.entity.Produto;
import br.com.ifba.sertaofrut.entity.SaidaEstoque;
import br.com.ifba.sertaofrut.enums.MotivoSaida;
import br.com.ifba.sertaofrut.exception.MovimentacaoInvalidaException;
import br.com.ifba.sertaofrut.exception.ProdutoNaoEncontradoException;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MovimentacaoEstoqueServiceTest {

    private static final LocalDate DATA = LocalDate.of(2026, 1, 15);

    private ProdutoIService produtoService;
    private MovimentacaoEstoqueService service;
    private Produto manga;

    @BeforeEach
    void preparar() {
        produtoService = new ProdutoService(new FakeProdutoRepository().criar());
        service = new MovimentacaoEstoqueService(
                new FakeMovimentacaoEstoqueRepository().criar(), produtoService);
        manga = produtoService.save(new Produto(0, "Polpa de Manga", 6.0));
    }

    @Test
    void registrarEntrada_deveAumentarOSaldo() {
        service.registrarEntrada(manga.getId(), DATA, 10);

        assertEquals(10, service.calcularSaldo(manga.getId()));
    }

    @Test
    void registrarSaida_comSaldoSuficiente_deveDiminuirOSaldo() {
        service.registrarEntrada(manga.getId(), DATA, 10);
        service.registrarSaida(manga.getId(), DATA, 4);

        assertEquals(6, service.calcularSaldo(manga.getId()));
    }

    @Test
    void registrarSaida_acimaDoSaldo_deveLancarExcecaoENaoRegistrar() {
        service.registrarEntrada(manga.getId(), DATA, 5);

        assertThrows(MovimentacaoInvalidaException.class,
                () -> service.registrarSaida(manga.getId(), DATA, 6));

        assertEquals(5, service.calcularSaldo(manga.getId()));
        assertEquals(1, service.historico(manga.getId()).size());
    }

    @Test
    void registrarEntrada_comQuantidadeInvalida_deveLancarExcecao() {
        assertThrows(MovimentacaoInvalidaException.class,
                () -> service.registrarEntrada(manga.getId(), DATA, 0));

        assertTrue(service.historico(manga.getId()).isEmpty());
    }

    @Test
    void registrarEntrada_comDataNula_deveLancarExcecao() {
        assertThrows(MovimentacaoInvalidaException.class,
                () -> service.registrarEntrada(manga.getId(), null, 5));
    }

    @Test
    void registrarEntrada_comProdutoInexistente_deveLancarExcecao() {
        assertThrows(ProdutoNaoEncontradoException.class,
                () -> service.registrarEntrada(999L, DATA, 5));
    }

    @Test
    void calcularSaldo_semMovimentacoes_deveSerZero() {
        assertEquals(0, service.calcularSaldo(manga.getId()));
    }

    @Test
    void historico_deveTrazerSoAsMovimentacoesDoProdutoNaOrdemDeRegistro() {
        Produto goiaba = produtoService.save(new Produto(0, "Polpa de Goiaba", 4.0));
        service.registrarEntrada(manga.getId(), DATA, 10);
        service.registrarSaida(manga.getId(), DATA, 3);
        service.registrarEntrada(goiaba.getId(), DATA, 20);

        List<MovimentacaoEstoque> historico = service.historico(manga.getId());

        assertEquals(2, historico.size());
        assertInstanceOf(EntradaEstoque.class, historico.get(0));
        assertInstanceOf(SaidaEstoque.class, historico.get(1));
        assertEquals(7, service.calcularSaldo(manga.getId()));
        assertEquals(20, service.calcularSaldo(goiaba.getId()));
    }
    
    @Test
    void registrarSaida_comMotivo_deveGuardarOMotivo() {
        service.registrarEntrada(manga.getId(), DATA, 10);

        MovimentacaoEstoque saida = service.registrarSaida(manga.getId(), DATA, 3, MotivoSaida.AMOSTRA);

        assertEquals(MotivoSaida.AMOSTRA, ((SaidaEstoque) saida).getMotivo());
    }

    @Test
    void registrarSaida_semMotivo_deveFicarSemMotivo() {
        service.registrarEntrada(manga.getId(), DATA, 10);

        MovimentacaoEstoque saida = service.registrarSaida(manga.getId(), DATA, 3);

        assertNull(((SaidaEstoque) saida).getMotivo());
    }
}