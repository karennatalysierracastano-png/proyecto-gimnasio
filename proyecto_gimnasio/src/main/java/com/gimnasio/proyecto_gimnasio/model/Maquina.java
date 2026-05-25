package com.gimnasio.proyecto_gimnasio.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "maquinas")
@Data
public class Maquina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @Column(name = "grupo_muscular")
    private String grupoMuscular;

    // "Disponible" o "En mantenimiento"
    private String estado;

    // Recomendaciones según perfil
    @Column(name = "recomendado_genero")
    private String recomendadoGenero; // Masculino, Femenino, Ambos

    @Column(name = "peso_min_kg")
    private Double pesoMinKg;

    @Column(name = "peso_max_kg")
    private Double pesoMaxKg;

    @Column(name = "condicion_contraindicada")
    private String condicionContraindicada;
}