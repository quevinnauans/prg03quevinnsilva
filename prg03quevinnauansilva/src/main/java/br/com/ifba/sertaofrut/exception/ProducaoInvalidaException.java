
package br.com.ifba.sertaofrut.exception;

public class ProducaoInvalidaException extends RuntimeException {
    
    public ProducaoInvalidaException(String mensagem){
        super(mensagem);
    }
}
