
package br.com.ifba.sertaofrut.exception;

public class MovimentacaoInvalidaException extends RuntimeException {
    
    public MovimentacaoInvalidaException(String mensagem){
        super(mensagem);
    }
}
