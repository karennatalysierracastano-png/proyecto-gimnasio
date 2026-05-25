package com.gimnasio.proyecto_gimnasio.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "socios")
@Data
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private String telefono;
    private String correo;
    private Integer edad;

    @Column(name = "peso_kg")
    private Double pesoKg;

    private String genero;

    @Column(name = "condicion_salud")
    private String condicionSalud;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @PrePersist
    public void prePersist() {
        if (this.fechaRegistro == null) {
            this.fechaRegistro = LocalDate.now();
        }
    }
}