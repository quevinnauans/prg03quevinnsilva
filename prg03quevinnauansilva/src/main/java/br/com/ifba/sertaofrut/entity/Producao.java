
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

@Entity
@Table(name = "producoes")
public class Producao extends PersistenceEntity {
    
    @Column(name = "data_producao", nullable = false)
    private LocalDate dataProducao;
    
    @Column(nullable = false, length = 60)
    private String fruta;
    
    @Column(name = "quantidade_produzida", nullable = false)
    private int quant_produzida;
    
    // cada producao é de um produto, no caso uma (polpa)
    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto; 
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusProducao status;
    
    // Entrada de estoque é gerada quando a produção é concluida
    @OneToOne
    @JoinColumn(name = "entrada_id", unique = true)
    private EntradaEstoque entrada;
    
    // Toda producao nasce já com o status EM_ANDAMENTO
    public Producao(){
        this.status = StatusProducao.EM_ANDAMENTO;
    }
    
    public Producao(LocalDate data, String fruta, int quant_produzida, Produto produto){
        this.dataProducao = data;
        this.fruta = fruta;
        this.quant_produzida = quant_produzida;
        this.produto = produto;
        this.status = StatusProducao.EM_ANDAMENTO; 
    }

    public LocalDate getData() {
        return dataProducao;
    }

    public void setData(LocalDate data) {
        this.dataProducao = data;
    }

    public String getFruta() {
        return fruta;
    }

    public void setFruta(String fruta) {
        this.fruta = fruta;
    }

    public int getQuant_produzida() {
        return quant_produzida;
    }

    public void setQuant_produzida(int quant_produzida) {
        this.quant_produzida = quant_produzida;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public StatusProducao getStatus() {
        return status;
    }

    public void setStatus(StatusProducao status) {
        this.status = status;
    }
    
    public EntradaEstoque getEntrada() {
        return entrada;
    }

    public void setEntrada(EntradaEstoque entrada) {
        this.entrada = entrada;
    }
}
