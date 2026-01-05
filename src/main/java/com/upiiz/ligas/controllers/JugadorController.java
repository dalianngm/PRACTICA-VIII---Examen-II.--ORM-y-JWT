package com.upiiz.ligas.controllers;

import com.upiiz.ligas.entities.Jugador;
import com.upiiz.ligas.repositories.JugadorRepository;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
@Tag(name = "Jugadores", description = "Gestión de jugadores")
public class JugadorController {

    private final JugadorRepository repo;

    public JugadorController(JugadorRepository repo) {
        this.repo = repo;
    }

    @Operation(
            summary = "Obtener jugadores",
            description = "Lista todos los jugadores registrados"
    )
    @GetMapping
    public List<Jugador> listar() {
        return repo.findAll();
    }

    @Operation(
            summary = "Crear jugador",
            description = "Registra un nuevo jugador (requiere JWT)"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PostMapping
    public Jugador guardar(@RequestBody Jugador jugador) {
        return repo.save(jugador);
    }
}


