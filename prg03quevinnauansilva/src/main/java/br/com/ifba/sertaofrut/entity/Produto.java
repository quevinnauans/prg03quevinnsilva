
package br.com.ifba.sertaofrut.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// entidade JPA: cada produto vai virar uma linha na tabela produto
@Entity
@Table(name = "produto")
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "movimentacoes")
@EqualsAndHashCode(exclude = "movimentacoes", callSuper = false)
public class Produto extends PersistenceEntity {
    
    @Column(name = "codigo", nullable = false, unique = true)
    @Getter
    @Setter
    private int codigo;
    
    @Column(nullable = false, unique = true)
    @Getter
    @Setter
    private String nome;
    
    @Getter
    @Setter
    private double preco;
    
    @Column(length = 255)
    @Getter
    @Setter
    private String descricao;
    
    // Lista de movimentações de estoque desse produto
    @Transient
    private List<MovimentacaoEstoque> movimentacoes = new ArrayList<>();
    
    // mantido porque os testes usam new Produto(codigo, nome, preco
    // se nao quebra os testes
    public Produto(int codigo, String nome, double preco){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }
    

    // Adiciona uma movimentação a lista, sem expor para alteração
        public void adicionaMovimentacao(MovimentacaoEstoque movimentacao){
            movimentacoes.add(movimentacao);
        }
        
        public List<MovimentacaoEstoque> getMovimentacoes(){
            return Collections.unmodifiableList(movimentacoes);
        }
}