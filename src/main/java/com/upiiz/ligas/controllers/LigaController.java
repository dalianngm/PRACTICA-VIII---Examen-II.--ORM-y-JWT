package com.upiiz.ligas.controllers;

import com.upiiz.ligas.entities.Liga;
import com.upiiz.ligas.repositories.LigaRepository;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/ligas")
@Tag(name = "Ligas", description = "Gestión de ligas deportivas")
public class LigaController {

    private final LigaRepository repo;

    public LigaController(LigaRepository repo) {
        this.repo = repo;
    }

    @Operation(
            summary = "Obtener todas las ligas",
            description = "Devuelve una lista de todas las ligas registradas"
    )
    @GetMapping
    public List<Liga> listar() {
        return repo.findAll();
    }

    @Operation(
            summary = "Crear una liga",
            description = "Crea una nueva liga (requiere JWT)"
    )
    @SecurityRequirement(name = "bearerAuth")
    @PostMapping
    public Liga guardar(@RequestBody Liga liga) {
        return repo.save(liga);
    }
}


