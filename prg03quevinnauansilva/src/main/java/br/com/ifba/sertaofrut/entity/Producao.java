package br.com.ifba.sertaofrut.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.sertaofrut.enums.StatusProducao;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "producoes")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"produto", "entrada"})
public class Producao extends PersistenceEntity {

    @Column(name = "data_producao", nullable = false)
    private LocalDate data;

    @Column(nullable = false, length = 60)
    private String fruta;

    @Column(name = "quantidade_produzida", nullable = false)
    private int quant_produzida;

    // cada producao é de um produto (polpa)
    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    // toda producao nasce ja com o status EM_ANDAMENTO
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusProducao status = StatusProducao.EM_ANDAMENTO;

    // entrada de estoque gerada quando a producao e concluida
    @OneToOne
    @JoinColumn(name = "entrada_id", unique = true)
    private EntradaEstoque entrada;

    public Producao(LocalDate data, String fruta, int quant_produzida, Produto produto) {
        this.data = data;
        this.fruta = fruta;
        this.quant_produzida = quant_produzida;
        this.produto = produto;
    }
}