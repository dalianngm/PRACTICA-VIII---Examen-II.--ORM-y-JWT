package com.upiiz.ligas.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Liga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String pais;
    private String temporadaActual;

    @OneToMany(mappedBy = "liga")
    private List<Equipo> equipos;
}