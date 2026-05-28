package com.apostas.api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "apostas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Aposta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal valor;

    @ManyToOne
    @JoinColumn(name = "apostador_id")
    private Apostador apostador;

    @ManyToOne
    @JoinColumn(name = "luta_id")
    private Luta luta;

    @ManyToOne
    @JoinColumn(name = "lutador_id")
    private Lutador lutador;
}

