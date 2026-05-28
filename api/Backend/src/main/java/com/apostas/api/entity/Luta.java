package com.apostas.api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "lutas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Luta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;

    @ManyToOne
    @JoinColumn(name = "lutador1_id")
    private Lutador lutador1;

    @ManyToOne
    @JoinColumn(name = "lutador2_id")
    private Lutador lutador2;
}

