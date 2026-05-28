package com.apostas.api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lutadores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lutador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String categoria;

    private String apelido;

    private String arte;
}

