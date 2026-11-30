package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.EvaluacionDTO;
import com.upc.backendintellijgrupo4.Entities.Evaluacion;
import com.upc.backendintellijgrupo4.Services.EvaluacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    // Si se envía leccionId se filtra por ese valor; si no, lista todo
    @GetMapping
    public List<Evaluacion> listar(@RequestParam(required = false) Long leccionId) {
        return evaluacionService.listarFiltrado(leccionId);
    }

    @GetMapping("/{id}")
    public Evaluacion buscarPorId(@PathVariable Long id) {
        return evaluacionService.buscarPorId(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Evaluacion guardar(@Valid @RequestBody EvaluacionDTO dto) {
        return evaluacionService.guardar(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Evaluacion modificar(@PathVariable Long id, @Valid @RequestBody EvaluacionDTO dto) {
        return evaluacionService.modificar(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        evaluacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
