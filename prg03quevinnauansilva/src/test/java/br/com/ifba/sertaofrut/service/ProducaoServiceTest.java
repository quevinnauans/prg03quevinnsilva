package br.com.ifba.sertaofrut.service;

import br.com.ifba.sertaofrut.entity.Producao;
import br.com.ifba.sertaofrut.entity.Produto;
import br.com.ifba.sertaofrut.enums.StatusProducao;
import br.com.ifba.sertaofrut.exception.ProducaoInvalidaException;
import br.com.ifba.sertaofrut.exception.ProducaoNaoEncontradaException;
import br.com.ifba.sertaofrut.exception.ProdutoNaoEncontradoException;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProducaoServiceTest {

    private static final LocalDate DATA = LocalDate.of(2026, 9, 1);

    private MovimentacaoEstoqueService movimentacaoService;
    private ProducaoService service;
    private Produto manga;

    @BeforeEach
    void preparar() {
        ProdutoIService produtoService = new ProdutoService(new FakeProdutoRepository().criar());
        movimentacaoService = new MovimentacaoEstoqueService(
                new FakeMovimentacaoEstoqueRepository().criar(), produtoService);
        service = new ProducaoService(
                new FakeProducaoRepository().criar(), produtoService, movimentacaoService);
        manga = produtoService.save(new Produto(0, "Polpa de Manga", 6.0));
    }

    @Test
    void registrar_comDadosValidos_deveSalvarEmAndamentoSemMexerNoEstoque() {
        Producao producao = service.registrar(manga.getId(), DATA, "Manga", 20);

        assertNotNull(producao.getId());
        assertEquals(StatusProducao.EM_ANDAMENTO, producao.getStatus());
        assertNull(producao.getEntrada());
        assertEquals(0, movimentacaoService.calcularSaldo(manga.getId()));
    }

    @Test
    void registrar_comFrutaVazia_deveLancarExcecao() {
        assertThrows(ProducaoInvalidaException.class,
                () -> service.registrar(manga.getId(), DATA, "  ", 20));
    }

    @Test
    void registrar_comQuantidadeInvalida_deveLancarExcecao() {
        assertThrows(ProducaoInvalidaException.class,
                () -> service.registrar(manga.getId(), DATA, "Manga", 0));
    }

    @Test
    void registrar_comDataNula_deveLancarExcecao() {
        assertThrows(ProducaoInvalidaException.class,
                () -> service.registrar(manga.getId(), null, "Manga", 20));
    }

    @Test
    void registrar_comProdutoInexistente_deveLancarExcecao() {
        assertThrows(ProdutoNaoEncontradoException.class,
                () -> service.registrar(999L, DATA, "Manga", 20));
    }

    @Test
    void concluir_deveMudarOStatusGerarAEntradaEAumentarOSaldo() {
        Producao producao = service.registrar(manga.getId(), DATA, "Manga", 20);

        Producao concluida = service.concluir(producao.getId());

        assertEquals(StatusProducao.CONCLUIDA, concluida.getStatus());
        assertNotNull(concluida.getEntrada());
        assertEquals(20, concluida.getEntrada().getQuantidade());
        assertEquals(20, movimentacaoService.calcularSaldo(manga.getId()));
    }

    @Test
    void concluir_producaoJaConcluida_deveLancarExcecaoESaldoNaoMuda() {
        Producao producao = service.registrar(manga.getId(), DATA, "Manga", 20);
        service.concluir(producao.getId());

        assertThrows(ProducaoInvalidaException.class, () -> service.concluir(producao.getId()));

        assertEquals(20, movimentacaoService.calcularSaldo(manga.getId()));
    }

    @Test
    void concluir_producaoInexistente_deveLancarExcecao() {
        assertThrows(ProducaoNaoEncontradaException.class, () -> service.concluir(999L));
    }

    @Test
    void listar_deveDevolverAMaisRecentePrimeiro() {
        service.registrar(manga.getId(), DATA, "Manga", 10);
        service.registrar(manga.getId(), DATA, "Manga", 30);

        List<Producao> historico = service.listar();

        assertEquals(2, historico.size());
        assertEquals(30, historico.get(0).getQuant_produzida());
        assertEquals(10, historico.get(1).getQuant_produzida());
    }
}