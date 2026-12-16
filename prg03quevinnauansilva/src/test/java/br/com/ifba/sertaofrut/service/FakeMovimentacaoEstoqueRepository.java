package br.com.ifba.sertaofrut.service;

import br.com.ifba.sertaofrut.entity.MovimentacaoEstoque;
import br.com.ifba.sertaofrut.repository.MovimentacaoEstoqueRepository;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

public class FakeMovimentacaoEstoqueRepository {

    private final List<MovimentacaoEstoque> movimentacoes = new ArrayList<>();
    private long proximoId = 1;

    public MovimentacaoEstoqueRepository criar() {
        return (MovimentacaoEstoqueRepository) Proxy.newProxyInstance(
                MovimentacaoEstoqueRepository.class.getClassLoader(),
                new Class<?>[]{MovimentacaoEstoqueRepository.class},
                (proxy, metodo, args) -> {
                    if (metodo.getName().equals("equals")) {
                        return proxy == args[0];
                    }
                    return tratar(metodo.getName(), args);
                });
    }

    // responde so aos metodos que o MovimentacaoEstoqueService usa
    private Object tratar(String metodo, Object[] args) {
        switch (metodo) {
            case "save":
                return salvar((MovimentacaoEstoque) args[0]);
            case "findByProdutoIdOrderByIdAsc":
                return filtrarPorProduto((Long) args[0]);
            case "toString":
                return "FakeMovimentacaoEstoqueRepository";
            case "hashCode":
                return System.identityHashCode(this);
            default:
                throw new UnsupportedOperationException("O fake nao implementa: " + metodo);
        }
    }

    private MovimentacaoEstoque salvar(MovimentacaoEstoque movimentacao) {
        movimentacao.setId(proximoId++);
        movimentacoes.add(movimentacao);
        return movimentacao;
    }

    // devolve na ordem em que foram salvas, como o "OrderByIdAsc" do banco
    private List<MovimentacaoEstoque> filtrarPorProduto(Long produtoId) {
        List<MovimentacaoEstoque> resultado = new ArrayList<>();
        for (MovimentacaoEstoque m : movimentacoes) {
            if (m.getProduto().getId().equals(produtoId)) {
                resultado.add(m);
            }
        }
        return resultado;
    }
    
}