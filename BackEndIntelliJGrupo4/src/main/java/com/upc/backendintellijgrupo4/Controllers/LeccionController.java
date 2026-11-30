package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.LeccionDTO;
import com.upc.backendintellijgrupo4.Entities.Leccion;
import com.upc.backendintellijgrupo4.Services.LeccionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lecciones")

public class LeccionController {

    private final LeccionService leccionService;

    public LeccionController(LeccionService leccionService) {
        this.leccionService = leccionService;
    }

    // Ejemplos: /api/lecciones?idiomaId=1 , /api/lecciones?nivelId=2 , /api/lecciones?idiomaId=1&nivelId=2
    @GetMapping
    public List<Leccion> listar(@RequestParam(required = false) Long idiomaId,
                                @RequestParam(required = false) Long nivelId) {
        return leccionService.listarFiltrado(idiomaId, nivelId);
    }

    @GetMapping("/{id}")
    public Leccion buscarPorId(@PathVariable Long id) {
        return leccionService.buscarPorId(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Leccion guardar(@Valid @RequestBody LeccionDTO leccionDTO) {
        return leccionService.guardar(leccionDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Leccion modificar(@PathVariable Long id, @Valid @RequestBody LeccionDTO leccionDTO) {
        return leccionService.modificar(id, leccionDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        leccionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
