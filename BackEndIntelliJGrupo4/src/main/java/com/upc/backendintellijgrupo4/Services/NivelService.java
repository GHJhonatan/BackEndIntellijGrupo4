package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.NivelDTO;
import com.upc.backendintellijgrupo4.Entities.Nivel;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.NivelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NivelService {

    private final NivelRepository nivelRepository;

    public NivelService(NivelRepository nivelRepository) {
        this.nivelRepository = nivelRepository;
    }

    public List<Nivel> listar() {
        return nivelRepository.findAll();
    }

    public Nivel buscarPorId(Long id) {
        return nivelRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Nivel no encontrado con id " + id));
    }

    public Nivel guardar(NivelDTO dto) {

        Nivel nivel = new Nivel();

        aplicar(nivel, dto);

        return nivelRepository.save(nivel);
    }

    public Nivel modificar(Long id, NivelDTO dto) {

        Nivel nivel = buscarPorId(id);

        aplicar(nivel, dto);

        return nivelRepository.save(nivel);
    }

    public void eliminar(Long id) {
        nivelRepository.delete(buscarPorId(id));
    }

    private void aplicar(Nivel nivel, NivelDTO dto) {
        nivel.setNombre(dto.getNombre());
        nivel.setOrden(dto.getOrden());
    }
}
