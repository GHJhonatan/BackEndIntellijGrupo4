package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.OpcionPreguntaDTO;
import com.upc.backendintellijgrupo4.Entities.OpcionPregunta;
import com.upc.backendintellijgrupo4.Entities.PreguntaEvaluacion;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.OpcionPreguntaRepository;
import com.upc.backendintellijgrupo4.Repositories.PreguntaEvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OpcionPreguntaService {

    private final OpcionPreguntaRepository opcionPreguntaRepository;
    private final PreguntaEvaluacionRepository preguntaEvaluacionRepository;

    public OpcionPreguntaService(OpcionPreguntaRepository opcionPreguntaRepository,
                                 PreguntaEvaluacionRepository preguntaEvaluacionRepository) {
        this.opcionPreguntaRepository = opcionPreguntaRepository;
        this.preguntaEvaluacionRepository = preguntaEvaluacionRepository;
    }

    public List<OpcionPregunta> listar() {
        return opcionPreguntaRepository.findAll();
    }

    // Si preguntaId es null se listan todas; si no hay resultados devuelve lista vacía
    public List<OpcionPregunta> listarFiltrado(Long preguntaId) {
        if (preguntaId == null) {
            return opcionPreguntaRepository.findAll();
        }
        return opcionPreguntaRepository.findByPreguntaId(preguntaId);
    }

    public OpcionPregunta buscarPorId(Long id) {
        return opcionPreguntaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Alternativa no encontrada con id " + id));
    }

    public OpcionPregunta guardar(OpcionPreguntaDTO dto) {

        OpcionPregunta opcion = new OpcionPregunta();

        aplicar(opcion, dto);

        return opcionPreguntaRepository.save(opcion);
    }

    public OpcionPregunta modificar(Long id, OpcionPreguntaDTO dto) {

        OpcionPregunta opcion = buscarPorId(id);

        aplicar(opcion, dto);

        return opcionPreguntaRepository.save(opcion);
    }

    public void eliminar(Long id) {
        opcionPreguntaRepository.delete(buscarPorId(id));
    }

    private void aplicar(OpcionPregunta opcion, OpcionPreguntaDTO dto) {

        PreguntaEvaluacion pregunta = preguntaEvaluacionRepository.findById(dto.getPreguntaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Pregunta no encontrada"));

        opcion.setPregunta(pregunta);
        opcion.setTextoOpcion(dto.getTextoOpcion());
        opcion.setEsCorrecta(dto.getEsCorrecta());
    }
}
