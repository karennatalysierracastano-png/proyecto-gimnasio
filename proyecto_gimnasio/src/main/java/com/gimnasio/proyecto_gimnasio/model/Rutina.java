package com.gimnasio.proyecto_gimnasio.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "rutinas")
@Data
public class Rutina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;
    private String nivel; // Principiante, Intermedio, Avanzado

    @Column(name = "genero_objetivo")
    private String generoObjetivo; // Masculino, Femenino, Ambos

    @Column(name = "edad_min")
    private Integer edadMin;

    @Column(name = "edad_max")
    private Integer edadMax;

    @Column(name = "peso_min_kg")
    private Double pesoMinKg;

    @Column(name = "peso_max_kg")
    private Double pesoMaxKg;

    @ManyToOne
    @JoinColumn(name = "maquina_id")
    private Maquina maquina;
}