
package br.com.ifba.sertaofrut.exception;

public class ProducaoNaoEncontradaException extends RuntimeException {
    
    public ProducaoNaoEncontradaException(Long id) {
        super("Produção não encontrada (id " + id + ").");
    }
}
