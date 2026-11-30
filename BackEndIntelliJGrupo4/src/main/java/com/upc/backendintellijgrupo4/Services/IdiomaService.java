package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.IdiomaDTO;
import com.upc.backendintellijgrupo4.Entities.Idioma;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.IdiomaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IdiomaService {

    private final IdiomaRepository idiomaRepository;

    public IdiomaService(IdiomaRepository idiomaRepository) {
        this.idiomaRepository = idiomaRepository;
    }

    public List<Idioma> listar() {
        return idiomaRepository.findAll();
    }

    public Idioma buscarPorId(Long id) {
        return idiomaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Idioma no encontrado con id " + id));
    }

    public Idioma guardar(IdiomaDTO dto) {

        Idioma idioma = new Idioma();

        aplicar(idioma, dto);

        return idiomaRepository.save(idioma);
    }

    public Idioma modificar(Long id, IdiomaDTO dto) {

        Idioma idioma = buscarPorId(id);

        aplicar(idioma, dto);

        return idiomaRepository.save(idioma);
    }

    public void eliminar(Long id) {
        idiomaRepository.delete(buscarPorId(id));
    }

    private void aplicar(Idioma idioma, IdiomaDTO dto) {
        idioma.setNombre(dto.getNombre());
        idioma.setDescripcion(dto.getDescripcion());
        idioma.setIconoUrl(dto.getIconoUrl());
    }
}
