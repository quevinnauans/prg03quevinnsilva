
package br.com.ifba.sertaofrut.controller;

import br.com.ifba.sertaofrut.entity.EntradaEstoque;
import br.com.ifba.sertaofrut.entity.MovimentacaoEstoque;
import br.com.ifba.sertaofrut.enums.MotivoSaida;
import br.com.ifba.sertaofrut.service.MovimentacaoEstoqueIService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

// recebe o pedido da tela e repassa para o service
@Controller
@RequiredArgsConstructor
public class MovimentacaoEstoqueController implements MovimentacaoEstoqueIController {
    
    private final MovimentacaoEstoqueIService service;
    
    @Override
    public EntradaEstoque registrarEntrada(Long produtoId, LocalDate data, int quantidade) {
        return service.registrarEntrada(produtoId, data, quantidade);
    }
    
    @Override
    public MovimentacaoEstoque registrarSaida(Long produtoId, LocalDate data, int quantidade, MotivoSaida motivo){
        return service.registrarSaida(produtoId, data, quantidade, motivo);
    }
    
    @Override
    public int calcularSaldo(Long produtoId){
        return service.calcularSaldo(produtoId);
    }
    
    @Override
    public List<MovimentacaoEstoque> historico(Long produtoId){
        return service.historico(produtoId);
    }
}
