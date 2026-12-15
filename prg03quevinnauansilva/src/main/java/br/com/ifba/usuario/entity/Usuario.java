
package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.interfaces.Autenticavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"senha", "cpf"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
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
    
    // Login é o identificador único do usuário
    @EqualsAndHashCode.Include
    @Column(nullable = false, length = 50, unique = true)
    private String login;
    
    @Getter(AccessLevel.NONE)
    @Column(nullable = false, length = 100)
    private String senha;
   
        public Usuario(String nome, String cpf, String login, String senha){
            this.nome = nome;
            this.cpf = cpf;
            this.login = login;
            this.senha = senha;
        }
        
        @Override
        public boolean autenticar(String login, String senha){
            return this.login.equals(login) && this.senha.equals(senha);
        }
        
}
