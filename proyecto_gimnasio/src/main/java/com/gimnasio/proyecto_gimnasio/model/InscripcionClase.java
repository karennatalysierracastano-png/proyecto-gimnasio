package com.gimnasio.proyecto_gimnasio.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "inscripciones_clases",
       uniqueConstraints = @UniqueConstraint(columnNames = {"socio_id", "clase_id"}))
@Data
public class InscripcionClase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "socio_id", nullable = false)
    private Socio socio;

    @ManyToOne
    @JoinColumn(name = "clase_id", nullable = false)
    private ClaseGrupal clase;
}