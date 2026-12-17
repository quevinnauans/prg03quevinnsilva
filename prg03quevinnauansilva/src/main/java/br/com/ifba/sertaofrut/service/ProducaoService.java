package br.com.ifba.sertaofrut.service;

import br.com.ifba.infrastructure.exception.FalhaDePersistenciaException;
import br.com.ifba.sertaofrut.entity.EntradaEstoque;
import br.com.ifba.sertaofrut.entity.Producao;
import br.com.ifba.sertaofrut.entity.Produto;
import br.com.ifba.sertaofrut.enums.StatusProducao;
import br.com.ifba.sertaofrut.exception.ProducaoInvalidaException;
import br.com.ifba.sertaofrut.exception.ProducaoNaoEncontradaException;
import br.com.ifba.sertaofrut.repository.ProducaoRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProducaoService implements ProducaoIService {

    private final ProducaoRepository repository;
    private final ProdutoIService produtoService;
    private final MovimentacaoEstoqueIService movimentacaoService;

    @Override
    public Producao registrar(Long produtoId, LocalDate data, String fruta, int quantidade) {
        validar(data, fruta, quantidade);
        Produto produto = produtoService.findById(produtoId);

        return executar("registrar producao", () -> {
            Producao producao = new Producao(data, fruta.trim(), quantidade, produto);
            Producao salva = repository.save(producao);
            log.info("Producao registrada: id={}, produtoId={}, quantidade={}",
                    salva.getId(), produto.getId(), quantidade);
            return salva;
        });
    }

    // conclui a producao e gera a entrada de estoque: as duas gravacoes na mesma transacao
    @Override
    @Transactional
    public Producao concluir(Long producaoId) {
        Producao producao = buscar(producaoId);
        if (producao.getStatus() == StatusProducao.CONCLUIDA) {
            throw new ProducaoInvalidaException("Esta produção já foi concluída.");
        }

        return executar("concluir producao", () -> {
            EntradaEstoque entrada = movimentacaoService.registrarEntrada(
                    producao.getProduto().getId(), producao.getData(), producao.getQuant_produzida());
            producao.setEntrada(entrada);
            producao.setStatus(StatusProducao.CONCLUIDA);
            Producao salva = repository.save(producao);
            log.info("Producao concluida: id={}, entradaId={}", salva.getId(), entrada.getId());
            return salva;
        });
    }

    @Override
    public List<Producao> listar() {
        return executar("listar producoes", repository::findAllByOrderByIdDesc);
    }

    private Producao buscar(Long id) {
        return executar("buscar producao", () -> repository.findById(id)
                .orElseThrow(() -> new ProducaoNaoEncontradaException(id)));
    }

    // regras de negocio: data, fruta e quantidade são obrigatorias
    private void validar(LocalDate data, String fruta, int quantidade) {
        if (data == null) {
            throw new ProducaoInvalidaException("Informe a data da produção.");
        }
        if (fruta == null || fruta.trim().isEmpty()) {
            throw new ProducaoInvalidaException("Informe a fruta utilizada.");
        }
        if (quantidade <= 0) {
            throw new ProducaoInvalidaException("A quantidade produzida deve ser maior que zero.");
        }
    }

    private <T> T executar(String operacao, Supplier<T> acao) {
        try {
            return acao.get();
        } catch (DataAccessException e) {
            log.error("Falha ao {}", operacao, e);
            throw new FalhaDePersistenciaException(operacao, e);
        }
    }
}