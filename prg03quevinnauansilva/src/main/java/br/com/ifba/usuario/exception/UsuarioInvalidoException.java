
package br.com.ifba.usuario.exception;

public class UsuarioInvalidoException extends RuntimeException {
    
    public UsuarioInvalidoException(String mensagem){
        super(mensagem);
    }
}
