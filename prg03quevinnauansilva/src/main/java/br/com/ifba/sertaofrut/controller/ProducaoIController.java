
package br.com.ifba.sertaofrut.controller;

import br.com.ifba.sertaofrut.entity.Producao;
import java.time.LocalDate;
import java.util.List;

public interface ProducaoIController {
    
    Producao registrar(Long produtoId, LocalDate data, String fruta, int quantidade);
    
    Producao concluir(Long producaoId);
    
    List<Producao> listar();
}
