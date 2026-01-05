package com.upiiz.ligas.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String ciudad;

    @ManyToOne
    private Liga liga;

    @OneToOne
    private Entrenador entrenador;

    @OneToMany(mappedBy = "equipo")
    private List<Jugador> jugadores;
}
