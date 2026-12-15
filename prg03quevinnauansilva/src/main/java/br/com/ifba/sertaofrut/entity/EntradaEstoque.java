
package br.com.ifba.sertaofrut.entity;

import br.com.ifba.sertaofrut.enums.TipoMovimentacao;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("ENTRADA")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EntradaEstoque extends MovimentacaoEstoque{
    
    public EntradaEstoque(LocalDate data, int quantidade){
        super(data, quantidade);
    }
    
    @Override
    public int aplicarNoEstoque(int estoqueAtual){
        return estoqueAtual + getQuantidade();
    }
    
    @Override
    public TipoMovimentacao getTipo(){
        return TipoMovimentacao.ENTRADA;
    }
}
