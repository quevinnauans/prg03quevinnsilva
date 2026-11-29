
package br.com.ifba.infrastructure.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

// superclasse de todas as entidades
// guarda apenas o id
@MappedSuperclass
public class PersistenceEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    @Setter // Mantido: FakeProdutoRepository teste usa setId
    private Long id;
    
}
