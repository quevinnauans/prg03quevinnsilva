
package br.com.ifba.sertaofrut.entity;

import br.com.ifba.sertaofrut.enums.MotivoSaida;
import br.com.ifba.sertaofrut.enums.TipoMovimentacao;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("SAIDA")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SaidaEstoque extends MovimentacaoEstoque{
    
    // O motivo é opcional venda ou amostra para divulgacao
    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private MotivoSaida motivo;
    
    public SaidaEstoque(LocalDate data, int quantidade){
        super(data, quantidade);
    }
    
     @Override
    public int aplicarNoEstoque(int estoqueAtual) {
        
        if(getQuantidade() > estoqueAtual){
            // Regra de negócio: Não permite retirar mais produtos do que existe no estoque
            throw new IllegalArgumentException("Estoque insuficiente!");
        }
        return estoqueAtual - getQuantidade();
    }

    @Override
    public TipoMovimentacao getTipo() {
        return TipoMovimentacao.SAIDA;
    }
}
