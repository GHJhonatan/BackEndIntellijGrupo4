package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.RolDTO;
import com.upc.backendintellijgrupo4.Entities.Rol;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.RolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolService {

    private final RolRepository rolRepository;

    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    public List<Rol> listar() {
        return rolRepository.findAll();
    }

    public Rol buscarPorId(Long id) {
        return rolRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado con id " + id));
    }

    public Rol guardar(RolDTO dto) {

        Rol rol = new Rol();

        aplicar(rol, dto);

        return rolRepository.save(rol);
    }

    public Rol modificar(Long id, RolDTO dto) {

        Rol rol = buscarPorId(id);

        aplicar(rol, dto);

        return rolRepository.save(rol);
    }

    public void eliminar(Long id) {
        rolRepository.delete(buscarPorId(id));
    }

    private void aplicar(Rol rol, RolDTO dto) {
        rol.setNombre(dto.getNombre());
        rol.setDescripcion(dto.getDescripcion());
    }
}
