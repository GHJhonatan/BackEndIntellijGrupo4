package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.ResultadoEvaluacionDTO;
import com.upc.backendintellijgrupo4.Security.UsuarioAutenticado;
import com.upc.backendintellijgrupo4.Services.ResultadoEvaluacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resultados-evaluacion")
public class ResultadoEvaluacionController {

    private final ResultadoEvaluacionService service;
    private final UsuarioAutenticado usuarioAutenticado;

    public ResultadoEvaluacionController(ResultadoEvaluacionService service,
                                         UsuarioAutenticado usuarioAutenticado) {
        this.service = service;
        this.usuarioAutenticado = usuarioAutenticado;
    }

    // El administrador ve todos los resultados; el estudiante solo los suyos
    @GetMapping
    public List<ResultadoEvaluacionDTO> listar(Authentication authentication) {
        if (usuarioAutenticado.esAdmin(authentication)) {
            return service.listar();
        }
        return service.listarPorUsuario(usuarioAutenticado.idDe(authentication));
    }

    @GetMapping("/{id}")
    public ResultadoEvaluacionDTO obtener(@PathVariable Long id, Authentication authentication) {
        ResultadoEvaluacionDTO resultado = service.obtener(id);
        usuarioAutenticado.validarPropietario(authentication, resultado.getUsuarioId());
        return resultado;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<ResultadoEvaluacionDTO> listarPorUsuario(@PathVariable Long usuarioId, Authentication authentication) {
        usuarioAutenticado.validarPropietario(authentication, usuarioId);
        return service.listarPorUsuario(usuarioId);
    }

    // El estudiante solo recibe los resultados que le pertenecen
    @GetMapping("/evaluacion/{evaluacionId}")
    public List<ResultadoEvaluacionDTO> listarPorEvaluacion(@PathVariable Long evaluacionId, Authentication authentication) {
        List<ResultadoEvaluacionDTO> resultados = service.listarPorEvaluacion(evaluacionId);

        if (usuarioAutenticado.esAdmin(authentication)) {
            return resultados;
        }

        Long usuarioId = usuarioAutenticado.idDe(authentication);

        return resultados.stream()
                .filter(r -> usuarioId.equals(r.getUsuarioId()))
                .toList();
    }

    @PostMapping
    public ResponseEntity<ResultadoEvaluacionDTO> crear(@RequestBody ResultadoEvaluacionDTO dto, Authentication authentication) {
        // Si el estudiante no envía su usuarioId se usa el del token
        if (dto.getUsuarioId() == null && !usuarioAutenticado.esAdmin(authentication)) {
            dto.setUsuarioId(usuarioAutenticado.idDe(authentication));
        }
        usuarioAutenticado.validarPropietario(authentication, dto.getUsuarioId());
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public ResultadoEvaluacionDTO actualizar(@PathVariable Long id, @RequestBody ResultadoEvaluacionDTO dto, Authentication authentication) {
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
