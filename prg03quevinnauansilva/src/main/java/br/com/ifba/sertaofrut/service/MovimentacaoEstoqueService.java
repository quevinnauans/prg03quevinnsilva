package br.com.ifba.sertaofrut.service;

import br.com.ifba.infrastructure.exception.FalhaDePersistenciaException;
import br.com.ifba.sertaofrut.entity.EntradaEstoque;
import br.com.ifba.sertaofrut.entity.GerenciadorEstoque;
import br.com.ifba.sertaofrut.entity.MovimentacaoEstoque;
import br.com.ifba.sertaofrut.entity.Produto;
import br.com.ifba.sertaofrut.entity.SaidaEstoque;
import br.com.ifba.sertaofrut.enums.MotivoSaida;
import br.com.ifba.sertaofrut.exception.MovimentacaoInvalidaException;
import br.com.ifba.sertaofrut.repository.MovimentacaoEstoqueRepository;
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
public class MovimentacaoEstoqueService implements MovimentacaoEstoqueIService {

    private final MovimentacaoEstoqueRepository repository;
    private final ProdutoIService produtoService;

    @Override
    @Transactional
    public EntradaEstoque registrarEntrada(Long produtoId, LocalDate data, int quantidade) {
        return registrar(produtoId, data, () -> new EntradaEstoque(data, quantidade));
    }

    @Override
    @Transactional
    public MovimentacaoEstoque registrarSaida(Long produtoId, LocalDate data, int quantidade) {
        return registrarSaida(produtoId, data, quantidade, null);
    }

    @Override
    @Transactional
    public MovimentacaoEstoque registrarSaida(Long produtoId, LocalDate data, int quantidade,
            MotivoSaida motivo) {
        return registrar(produtoId, data, () -> {
            SaidaEstoque saida = new SaidaEstoque(data, quantidade);
            saida.setMotivo(motivo);
            return saida;
        });
    }

    @Override
    public int calcularSaldo(Long produtoId) {
        Produto produto = produtoService.findById(produtoId);
        return executar("calcular saldo", () -> saldoAtual(produto.getId()));
    }

    @Override
    public List<MovimentacaoEstoque> historico(Long produtoId) {
        Produto produto = produtoService.findById(produtoId);
        return executar("listar movimentacoes",
                () -> repository.findByProdutoIdOrderByIdAsc(produto.getId()));
    }

    private <T extends MovimentacaoEstoque> T registrar(Long produtoId, LocalDate data,
            Supplier<T> criar) {
        if (data == null) {
            throw new MovimentacaoInvalidaException("Informe a data da movimentação.");
        }
        Produto produto = produtoService.findById(produtoId);
        T movimentacao = aplicarRegras(criar);   // quantidade > 0

        return executar("registrar movimentacao", () -> {
            int saldo = saldoAtual(produto.getId());
            // a saida nao pode passar do saldo: o proprio objeto valida
            aplicarRegras(() -> GerenciadorEstoque.processarMovimentacao(movimentacao, saldo));

            movimentacao.setProduto(produto);
            T salva = repository.save(movimentacao);
            log.info("Movimentacao registrada: tipo={}, produtoId={}, quantidade={}",
                    salva.getTipo(), produto.getId(), salva.getQuantidade());
            return salva;
        });
    }

    // cada movimentacao aplica o seu efeito, na ordem de registro
    private int saldoAtual(Long produtoId) {
        int saldo = 0;
        for (MovimentacaoEstoque m : repository.findByProdutoIdOrderByIdAsc(produtoId)) {
            saldo = GerenciadorEstoque.processarMovimentacao(m, saldo);
        }
        return saldo;
    }

    // as regras do dominio lancam IllegalArgumentException
    private <T> T aplicarRegras(Supplier<T> acao) {
        try {
            return acao.get();
        } catch (IllegalArgumentException e) {
            throw new MovimentacaoInvalidaException(e.getMessage());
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