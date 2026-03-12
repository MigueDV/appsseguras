package com.example.examen_parcial.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="trabajadores")
@Data
public class Trabajador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombre_completo", nullable=false)
    private String nombreCompleto;

    @Column(nullable=false, unique=true)
    private String dni;

    @Column(nullable=false)
    private String area;

    @Column(nullable=false)
    private String email;

}
