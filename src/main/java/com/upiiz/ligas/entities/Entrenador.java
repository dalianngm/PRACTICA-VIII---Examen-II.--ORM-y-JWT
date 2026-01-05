package com.upiiz.ligas.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int experiencia;
    private String nacionalidad;
}
