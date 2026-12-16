package br.com.ifba.sertaofrut.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.sertaofrut.enums.TipoMovimentacao;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Classe abstrata: define o que toda a movimentação de estoque terá em comum
// SINGLE_TABLE: entradas e saidas ficam na mesma tabela, separadas pela coluna "tipo"
@Entity
@Table(name = "movimentacoes_estoque")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING, length = 10)
@NoArgsConstructor(access = AccessLevel.PROTECTED)   
public abstract class MovimentacaoEstoque extends PersistenceEntity {

    @Column(name = "data_movimentacao", nullable = false)
    private LocalDate dataMovimentacao;

    @Column(nullable = false)
    private int quantidade;

    // produto da movimentacao em que o service liga antes de salvar
    @Getter
    @Setter
    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    public MovimentacaoEstoque(LocalDate data, int quantidade) {
        // Regra do sistema: Não pode criar uma movimentacao com quantidade invalida
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade informada é inválida!");
        }
        this.dataMovimentacao = data;
        this.quantidade = quantidade;
    }

    public LocalDate getData() {
        return dataMovimentacao;
    }

    public void setData(LocalDate data) {
        this.dataMovimentacao = data;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida!");
        }
        this.quantidade = quantidade;
    }

    // cada subclasse decide como aplica a movimentação no estoque
    public abstract int aplicarNoEstoque(int estoqueAtual);

    // cada subclasse devolve o seu proprio tipo
    public abstract TipoMovimentacao getTipo();
}