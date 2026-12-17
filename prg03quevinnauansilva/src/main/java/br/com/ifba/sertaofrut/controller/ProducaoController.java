
package br.com.ifba.sertaofrut.controller;

import br.com.ifba.sertaofrut.entity.Producao;
import br.com.ifba.sertaofrut.service.ProducaoIService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

// recebe o pedido da tela e repassa para o service de producao
@Controller
@RequiredArgsConstructor
public class ProducaoController implements ProducaoIController {
    
    private final ProducaoIService service;
    
    @Override
    public Producao registrar(Long produtoId, LocalDate data, String fruta, int quantidade){
        return service.registrar(produtoId, data, fruta, quantidade);
    }
    
    @Override
    public Producao concluir(Long produtoId){
        return service.concluir(produtoId);
    }
    
    @Override
    public List<Producao> listar(){
        return service.listar();
    }
}
