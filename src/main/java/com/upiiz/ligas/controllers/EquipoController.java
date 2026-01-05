package com.upiiz.ligas.controllers;

import com.upiiz.ligas.entities.Equipo;
import com.upiiz.ligas.repositories.EquipoRepository;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
@Tag(name = "Equipos", description = "Gestión de equipos")
public class EquipoController {

    private final EquipoRepository repo;

    public EquipoController(EquipoRepository repo) {
        this.repo = repo;
    }

    @Operation(
            summary = "Obtener equipos",
            description = "Devuelve todos los equipos registrados"
    )
    @GetMapping
    public List<Equipo> listar() {
        return repo.findAll();
    }

    @Operation(
            summary = "Crear equipo",
            description = "Crea un nuevo equipo (requiere JWT)"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PostMapping
    public Equipo guardar(@RequestBody Equipo equipo) {
        return repo.save(equipo);
    }
}


