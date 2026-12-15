
package br.com.ifba.sertaofrut.repository;

import br.com.ifba.sertaofrut.entity.MovimentacaoEstoque;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long> {
    
    // Na ordem que foram registradas, o saldo é calculado nessa mesma ordem
    List<MovimentacaoEstoque> findByProdutoIdOrderByIdAsc(Long produtoId);
}
