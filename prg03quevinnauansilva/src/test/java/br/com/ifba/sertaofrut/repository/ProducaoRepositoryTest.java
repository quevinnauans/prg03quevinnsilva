package br.com.ifba.sertaofrut.repository;

import br.com.ifba.sertaofrut.entity.Producao;
import br.com.ifba.sertaofrut.entity.Produto;
import br.com.ifba.sertaofrut.enums.StatusProducao;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(properties = {
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.flyway.enabled=false"
})
class ProducaoRepositoryTest {

    private static final LocalDate DATA = LocalDate.of(2026, 9, 1);

    private final ProducaoRepository repository;
    private final ProdutoRepository produtoRepository;

    @Autowired
    ProducaoRepositoryTest(ProducaoRepository repository, ProdutoRepository produtoRepository) {
        this.repository = repository;
        this.produtoRepository = produtoRepository;
    }

    private Produto novoProduto(int codigo, String nome) {
        return produtoRepository.save(new Produto(codigo, nome, 6.0));
    }

    @Test
    void save_deveGravarProducaoComProdutoEStatusEmAndamento() {
        Produto manga = novoProduto(1, "Polpa de Manga");

        Producao salva = repository.saveAndFlush(new Producao(DATA, "Manga", 20, manga));

        assertNotNull(salva.getId());
        assertEquals(StatusProducao.EM_ANDAMENTO, salva.getStatus());
        assertEquals(manga.getId(), salva.getProduto().getId());
    }

    @Test
    void findAllByOrderByIdDesc_deveDevolverAMaisRecentePrimeiro() {
        Produto manga = novoProduto(1, "Polpa de Manga");
        repository.save(new Producao(DATA, "Manga", 10, manga));
        repository.save(new Producao(DATA, "Manga", 30, manga));

        List<Producao> historico = repository.findAllByOrderByIdDesc();

        assertEquals(2, historico.size());
        assertEquals(30, historico.get(0).getQuant_produzida());
        assertEquals(10, historico.get(1).getQuant_produzida());
    }

    @Test
    void save_semProduto_deveSerRejeitadoPeloBanco() {
        Producao semProduto = new Producao();
        semProduto.setData(DATA);
        semProduto.setFruta("Manga");
        semProduto.setQuant_produzida(5);

        assertThrows(DataIntegrityViolationException.class,
                () -> repository.saveAndFlush(semProduto));
    }
}