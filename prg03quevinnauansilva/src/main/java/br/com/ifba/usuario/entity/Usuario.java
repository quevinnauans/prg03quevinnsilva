
package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.interfaces.Autenticavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario")
public class Usuario extends PersistenceEntity implements Autenticavel {
    @Column(nullable = false, length = 120)
    private String nome;
    
    @Column(nullable = false, length = 11, unique = true)
    private String cpf;
    
    @Column(length = 30)
    private String genero;
    
    @Column(name = "data_nascimento", length = 10)
    private String dataNascimento;
    
    @Column(length = 20)
    private String telefone;
    
    @Column(length = 120)
    private String email;
    
    @Column(nullable = false, length = 50, unique = true)
    private String login;
    
    @Column(nullable = false, length = 100)
    private String senha;
   
    public Usuario(){
        
    }
        public Usuario(String nome, String cpf, String login, String senha){
            this.nome = nome;
            this.cpf = cpf;
            this.login = login;
            this.senha = senha;
        }
   
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    // o getSenha foi removido por segurança, pois não era utilizado

    public void setSenha(String senha) {
        this.senha = senha;
    }
        
    // método autenticar
        @Override
        public boolean autenticar(String login, String senha){
            return this.login.equals(login) && this.senha.equals(senha);
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj){
                return true;
            }
            if (obj == null || getClass() != obj.getClass()){
                return false;
            }
            Usuario outro = (Usuario) obj;
            // dois usuarios sao iguais se tiverem o mesmo login,
            // pois o login é o identificador unico do usuario no sistema
            return login != null && login.equals(outro.login);
    }
        @Override
        public int hashCode() {
            if (login != null) {
            return login.hashCode();
        }

        return 0;
    }
        
}
