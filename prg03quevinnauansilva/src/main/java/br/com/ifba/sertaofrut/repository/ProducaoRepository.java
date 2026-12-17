
package br.com.ifba.sertaofrut.repository;

import br.com.ifba.sertaofrut.entity.Producao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProducaoRepository extends JpaRepository<Producao, Long> {
    
    // Histórico de Produções: A mais recente primeiro
    List<Producao> findAllByOrderByIdDesc();
}
