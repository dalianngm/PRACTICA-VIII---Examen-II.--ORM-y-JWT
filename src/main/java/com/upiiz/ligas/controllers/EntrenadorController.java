package com.upiiz.ligas.controllers;

import com.upiiz.ligas.entities.Entrenador;
import com.upiiz.ligas.repositories.EntrenadorRepository;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/entrenadores")
@Tag(name = "Entrenadores", description = "Gestión de entrenadores")
public class EntrenadorController {

    private final EntrenadorRepository repo;

    public EntrenadorController(EntrenadorRepository repo) {
        this.repo = repo;
    }

    @Operation(
            summary = "Obtener entrenadores",
            description = "Lista todos los entrenadores"
    )
    @GetMapping
    public List<Entrenador> listar() {
        return repo.findAll();
    }

    @Operation(
            summary = "Crear entrenador",
            description = "Registra un nuevo entrenador (requiere JWT)"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PostMapping
    public Entrenador guardar(@RequestBody Entrenador entrenador) {
        return repo.save(entrenador);
    }
}


