package com.example.examin2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jugadores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_jugador")
    private Long id_jugador;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "saldo")
    private double saldo;

    @Column(name = "estado")
    private boolean estado;
}
