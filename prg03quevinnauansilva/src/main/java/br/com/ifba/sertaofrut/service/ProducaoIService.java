
package br.com.ifba.sertaofrut.service;

import br.com.ifba.sertaofrut.entity.Producao;
import java.time.LocalDate;
import java.util.List;

public interface ProducaoIService {
    
    Producao registrar(Long produtoId, LocalDate data, String fruta, int quantidade);

    Producao concluir(Long producaoId);

    List<Producao> listar();
}
