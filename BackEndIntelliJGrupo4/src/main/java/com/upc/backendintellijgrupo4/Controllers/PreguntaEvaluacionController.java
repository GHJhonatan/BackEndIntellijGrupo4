package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.PreguntaEvaluacionDTO;
import com.upc.backendintellijgrupo4.Entities.PreguntaEvaluacion;
import com.upc.backendintellijgrupo4.Services.PreguntaEvaluacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/preguntas-evaluacion")
public class PreguntaEvaluacionController {

    private final PreguntaEvaluacionService preguntaEvaluacionService;

    public PreguntaEvaluacionController(PreguntaEvaluacionService preguntaEvaluacionService) {
        this.preguntaEvaluacionService = preguntaEvaluacionService;
    }

    // Si se envía evaluacionId se filtra por ese valor; si no, lista todo
    @GetMapping
    public List<PreguntaEvaluacion> listar(@RequestParam(required = false) Long evaluacionId) {
        return preguntaEvaluacionService.listarFiltrado(evaluacionId);
    }

    @GetMapping("/{id}")
    public PreguntaEvaluacion buscarPorId(@PathVariable Long id) {
        return preguntaEvaluacionService.buscarPorId(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public PreguntaEvaluacion guardar(@Valid @RequestBody PreguntaEvaluacionDTO dto) {
        return preguntaEvaluacionService.guardar(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public PreguntaEvaluacion modificar(@PathVariable Long id, @Valid @RequestBody PreguntaEvaluacionDTO dto) {
        return preguntaEvaluacionService.modificar(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        preguntaEvaluacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
