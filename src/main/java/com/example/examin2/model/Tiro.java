package com.example.examin2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tiros")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tiro")
    private Long id_tiro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_partida")
    private Partida id_partida;

    @Column(name = "valor_dado_1")
    private int valor_dado_1;

    @Column(name = "valor_dado_2")
    private int valor_dado_2;

    @Column(name = "suma")
    private int suma;

    @Column(name = "es_ganador")
    private boolean es_ganador;
}
