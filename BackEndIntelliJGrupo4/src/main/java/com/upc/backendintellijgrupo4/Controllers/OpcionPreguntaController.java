package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.OpcionPreguntaDTO;
import com.upc.backendintellijgrupo4.Entities.OpcionPregunta;
import com.upc.backendintellijgrupo4.Services.OpcionPreguntaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/opciones-pregunta")
public class OpcionPreguntaController {

    private final OpcionPreguntaService opcionPreguntaService;

    public OpcionPreguntaController(OpcionPreguntaService opcionPreguntaService) {
        this.opcionPreguntaService = opcionPreguntaService;
    }

    // Si se envía preguntaId se filtra por ese valor; si no, lista todo
    @GetMapping
    public List<OpcionPregunta> listar(@RequestParam(required = false) Long preguntaId) {
        return opcionPreguntaService.listarFiltrado(preguntaId);
    }

    @GetMapping("/{id}")
    public OpcionPregunta buscarPorId(@PathVariable Long id) {
        return opcionPreguntaService.buscarPorId(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public OpcionPregunta guardar(@Valid @RequestBody OpcionPreguntaDTO dto) {
        return opcionPreguntaService.guardar(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public OpcionPregunta modificar(@PathVariable Long id, @Valid @RequestBody OpcionPreguntaDTO dto) {
        return opcionPreguntaService.modificar(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        opcionPreguntaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
