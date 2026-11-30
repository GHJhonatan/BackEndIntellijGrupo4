package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.LeccionDTO;
import com.upc.backendintellijgrupo4.Entities.Idioma;
import com.upc.backendintellijgrupo4.Entities.Leccion;
import com.upc.backendintellijgrupo4.Entities.Nivel;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.IdiomaRepository;
import com.upc.backendintellijgrupo4.Repositories.LeccionRepository;
import com.upc.backendintellijgrupo4.Repositories.NivelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class LeccionService {

    private final LeccionRepository leccionRepository;
    private final IdiomaRepository idiomaRepository;
    private final NivelRepository nivelRepository;

    public LeccionService(LeccionRepository leccionRepository,
                          IdiomaRepository idiomaRepository,
                          NivelRepository nivelRepository) {
        this.leccionRepository = leccionRepository;
        this.idiomaRepository = idiomaRepository;
        this.nivelRepository = nivelRepository;
    }

    public List<Leccion> listar() {
        return leccionRepository.findAll();
    }

    // Filtros opcionales: por idioma, por nivel o por ambos
    public List<Leccion> listarFiltrado(Long idiomaId, Long nivelId) {

        if (idiomaId != null && nivelId != null) {
            return leccionRepository.findByIdiomaIdAndNivelId(idiomaId, nivelId);
        }

        if (idiomaId != null) {
            return leccionRepository.findByIdiomaId(idiomaId);
        }

        if (nivelId != null) {
            return leccionRepository.findByNivelId(nivelId);
        }

        return leccionRepository.findAll();
    }

    public Leccion buscarPorId(Long id) {
        return leccionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Leccion no encontrada con id " + id));
    }

    public Leccion guardar(LeccionDTO leccionDTO) {

        Leccion leccion = new Leccion();

        aplicar(leccion, leccionDTO);

        return leccionRepository.save(leccion);
    }

    public Leccion modificar(Long id, LeccionDTO leccionDTO) {

        Leccion leccion = buscarPorId(id);

        aplicar(leccion, leccionDTO);

        return leccionRepository.save(leccion);
    }

    public void eliminar(Long id) {
        leccionRepository.delete(buscarPorId(id));
    }

    private void aplicar(Leccion leccion, LeccionDTO leccionDTO) {

        Idioma idioma = idiomaRepository.findById(leccionDTO.getIdiomaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Idioma no encontrado"));

        Nivel nivel = nivelRepository.findById(leccionDTO.getNivelId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Nivel no encontrado"));

        leccion.setIdioma(idioma);
        leccion.setNivel(nivel);
        leccion.setTitulo(leccionDTO.getTitulo());
        leccion.setDescripcion(leccionDTO.getDescripcion());
        leccion.setTipoContenido(leccionDTO.getTipoContenido());
        leccion.setUrlContenido(leccionDTO.getUrlContenido());
        leccion.setDuracionMin(leccionDTO.getDuracionMin());
        leccion.setOrden(leccionDTO.getOrden());
    }

}
