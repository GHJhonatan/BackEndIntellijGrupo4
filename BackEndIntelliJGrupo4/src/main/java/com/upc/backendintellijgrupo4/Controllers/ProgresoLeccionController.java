package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.ProgresoLeccionDTO;
import com.upc.backendintellijgrupo4.Security.UsuarioAutenticado;
import com.upc.backendintellijgrupo4.Services.ProgresoLeccionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progreso-lecciones")
public class ProgresoLeccionController {

    private final ProgresoLeccionService service;
    private final UsuarioAutenticado usuarioAutenticado;

    public ProgresoLeccionController(ProgresoLeccionService service,
                                     UsuarioAutenticado usuarioAutenticado) {
        this.service = service;
        this.usuarioAutenticado = usuarioAutenticado;
    }

    // El administrador ve todo el progreso; el estudiante solo el suyo
    @GetMapping
    public List<ProgresoLeccionDTO> listar(Authentication authentication) {
        if (usuarioAutenticado.esAdmin(authentication)) {
            return service.listar();
        }
        return service.listarPorUsuario(usuarioAutenticado.idDe(authentication));
    }

    @GetMapping("/{id}")
    public ProgresoLeccionDTO obtener(@PathVariable Long id, Authentication authentication) {
        ProgresoLeccionDTO progreso = service.obtener(id);
        usuarioAutenticado.validarPropietario(authentication, progreso.getUsuarioId());
        return progreso;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<ProgresoLeccionDTO> listarPorUsuario(@PathVariable Long usuarioId, Authentication authentication) {
        usuarioAutenticado.validarPropietario(authentication, usuarioId);
        return service.listarPorUsuario(usuarioId);
    }

    @PostMapping
    public ResponseEntity<ProgresoLeccionDTO> crear(@RequestBody ProgresoLeccionDTO dto, Authentication authentication) {
        // Si el estudiante no envía su usuarioId se usa el del token
        if (dto.getUsuarioId() == null && !usuarioAutenticado.esAdmin(authentication)) {
            dto.setUsuarioId(usuarioAutenticado.idDe(authentication));
        }
        usuarioAutenticado.validarPropietario(authentication, dto.getUsuarioId());
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public ProgresoLeccionDTO actualizar(@PathVariable Long id, @RequestBody ProgresoLeccionDTO dto, Authentication authentication) {
        usuarioAutenticado.validarPropietario(authentication, service.obtener(id).getUsuarioId());
        if (dto.getUsuarioId() == null && !usuarioAutenticado.esAdmin(authentication)) {
            dto.setUsuarioId(usuarioAutenticado.idDe(authentication));
        }
        usuarioAutenticado.validarPropietario(authentication, dto.getUsuarioId());
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id, Authentication authentication) {
        usuarioAutenticado.validarPropietario(authentication, service.obtener(id).getUsuarioId());
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
