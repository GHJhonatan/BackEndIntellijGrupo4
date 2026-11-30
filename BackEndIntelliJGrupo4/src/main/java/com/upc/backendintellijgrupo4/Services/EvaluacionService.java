package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.EvaluacionDTO;
import com.upc.backendintellijgrupo4.Entities.Evaluacion;
import com.upc.backendintellijgrupo4.Entities.Leccion;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.EvaluacionRepository;
import com.upc.backendintellijgrupo4.Repositories.LeccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;
    private final LeccionRepository leccionRepository;

    public EvaluacionService(EvaluacionRepository evaluacionRepository,
                             LeccionRepository leccionRepository) {
        this.evaluacionRepository = evaluacionRepository;
        this.leccionRepository = leccionRepository;
    }

    public List<Evaluacion> listar() {
        return evaluacionRepository.findAll();
    }

    // Si leccionId es null se listan todas
    public List<Evaluacion> listarFiltrado(Long leccionId) {
        if (leccionId == null) {
            return evaluacionRepository.findAll();
        }
        return evaluacionRepository.findByLeccionId(leccionId);
    }

    public Evaluacion buscarPorId(Long id) {
        return evaluacionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Evaluacion no encontrada con id " + id));
    }

    public Evaluacion guardar(EvaluacionDTO evaluacionDTO) {

        Evaluacion evaluacion = new Evaluacion();

        aplicar(evaluacion, evaluacionDTO);

        return evaluacionRepository.save(evaluacion);
    }

    public Evaluacion modificar(Long id, EvaluacionDTO evaluacionDTO) {

        Evaluacion evaluacion = buscarPorId(id);

        aplicar(evaluacion, evaluacionDTO);

        return evaluacionRepository.save(evaluacion);
    }

    public void eliminar(Long id) {
        evaluacionRepository.delete(buscarPorId(id));
    }

    private void aplicar(Evaluacion evaluacion, EvaluacionDTO evaluacionDTO) {

        Leccion leccion = leccionRepository.findById(evaluacionDTO.getLeccionId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Leccion no encontrada"));

        evaluacion.setLeccion(leccion);
        evaluacion.setTitulo(evaluacionDTO.getTitulo());
        evaluacion.setCantidadPreguntas(evaluacionDTO.getCantidadPreguntas());
        evaluacion.setDuracionMin(evaluacionDTO.getDuracionMin());
    }
}
