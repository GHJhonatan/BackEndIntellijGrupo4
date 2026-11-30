package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.PreguntaEvaluacionDTO;
import com.upc.backendintellijgrupo4.Entities.Evaluacion;
import com.upc.backendintellijgrupo4.Entities.PreguntaEvaluacion;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.EvaluacionRepository;
import com.upc.backendintellijgrupo4.Repositories.PreguntaEvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PreguntaEvaluacionService {

    private final PreguntaEvaluacionRepository preguntaEvaluacionRepository;
    private final EvaluacionRepository evaluacionRepository;

    public PreguntaEvaluacionService(PreguntaEvaluacionRepository preguntaEvaluacionRepository,
                                     EvaluacionRepository evaluacionRepository) {
        this.preguntaEvaluacionRepository = preguntaEvaluacionRepository;
        this.evaluacionRepository = evaluacionRepository;
    }

    public List<PreguntaEvaluacion> listar() {
        return preguntaEvaluacionRepository.findAll();
    }

    // Si evaluacionId es null se listan todas
    public List<PreguntaEvaluacion> listarFiltrado(Long evaluacionId) {
        if (evaluacionId == null) {
            return preguntaEvaluacionRepository.findAll();
        }
        return preguntaEvaluacionRepository.findByEvaluacionId(evaluacionId);
    }

    public PreguntaEvaluacion buscarPorId(Long id) {
        return preguntaEvaluacionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Pregunta no encontrada con id " + id));
    }

    public PreguntaEvaluacion guardar(PreguntaEvaluacionDTO dto) {

        PreguntaEvaluacion pregunta = new PreguntaEvaluacion();

        aplicar(pregunta, dto);

        return preguntaEvaluacionRepository.save(pregunta);
    }

    public PreguntaEvaluacion modificar(Long id, PreguntaEvaluacionDTO dto) {

        PreguntaEvaluacion pregunta = buscarPorId(id);

        aplicar(pregunta, dto);

        return preguntaEvaluacionRepository.save(pregunta);
    }

    public void eliminar(Long id) {
        preguntaEvaluacionRepository.delete(buscarPorId(id));
    }

    private void aplicar(PreguntaEvaluacion pregunta, PreguntaEvaluacionDTO dto) {

        Evaluacion evaluacion = evaluacionRepository.findById(dto.getEvaluacionId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Evaluacion no encontrada"));

        pregunta.setEvaluacion(evaluacion);
        pregunta.setEnunciado(dto.getEnunciado());
        pregunta.setTipo(dto.getTipo());
        pregunta.setRespuestaCorrecta(dto.getRespuestaCorrecta());
    }
}
