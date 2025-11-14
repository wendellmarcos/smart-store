package br.com.wmw.smart_store.entity;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Entity

@AllArgsConstructor
@Getter
@Setter
public class AddressEntity {

    private Long id;
    private String cidade;
    private String estado;
    private String cep;
    private String rua;
    private String numero;
}
