package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.IdiomaDTO;
import com.upc.backendintellijgrupo4.Entities.Idioma;
import com.upc.backendintellijgrupo4.Services.IdiomaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/idiomas")
public class IdiomaController {

    private final IdiomaService idiomaService;

    public IdiomaController(IdiomaService idiomaService) {
        this.idiomaService = idiomaService;
    }

    @GetMapping
    public List<Idioma> listar() {
        return idiomaService.listar();
    }

    @GetMapping("/{id}")
    public Idioma buscarPorId(@PathVariable Long id) {
        return idiomaService.buscarPorId(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Idioma guardar(@Valid @RequestBody IdiomaDTO dto) {
        return idiomaService.guardar(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Idioma modificar(@PathVariable Long id, @Valid @RequestBody IdiomaDTO dto) {
        return idiomaService.modificar(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        idiomaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
