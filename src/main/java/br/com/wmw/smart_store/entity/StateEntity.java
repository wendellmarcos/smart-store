package br.com.wmw.smart_store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity

@Table(name = "tb_state")
public class StateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id_state;

    private String name;

    private String uf;
}
