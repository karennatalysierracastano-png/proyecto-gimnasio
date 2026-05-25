package com.gimnasio.proyecto_gimnasio.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "clases_grupales")
@Data
public class ClaseGrupal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private String instructor;
    private String horario;

    @Column(name = "cupo_total")
    private Integer cupoTotal;

    @Column(name = "cupo_disponible")
    private Integer cupoDisponible;
}