package com.apostas.api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "apostadores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Apostador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private Integer idade;

    @Column(unique = true)
    private String email;

    private String senha;

    private String chavePix;
}
