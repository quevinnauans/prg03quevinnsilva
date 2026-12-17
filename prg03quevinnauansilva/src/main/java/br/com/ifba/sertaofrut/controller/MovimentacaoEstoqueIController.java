
package br.com.ifba.sertaofrut.controller;

import br.com.ifba.sertaofrut.entity.EntradaEstoque;
import br.com.ifba.sertaofrut.entity.MovimentacaoEstoque;
import br.com.ifba.sertaofrut.enums.MotivoSaida;
import java.time.LocalDate;
import java.util.List;

public interface MovimentacaoEstoqueIController {
    
    EntradaEstoque registrarEntrada(Long produtoId, LocalDate data, int quantidade);
    
    MovimentacaoEstoque registrarSaida(Long produtoId, LocalDate data, int quantidade, MotivoSaida motivo);
    
    int calcularSaldo(Long produtoId);
    
    List<MovimentacaoEstoque> historico(Long produtoId);
}
