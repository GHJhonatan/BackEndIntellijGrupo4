package com.upc.backendintellijgrupo4.Repositories;

import com.upc.backendintellijgrupo4.Entities.Leccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeccionRepository extends JpaRepository<Leccion, Long> {

    List<Leccion> findByIdiomaId(Long idiomaId);

    List<Leccion> findByNivelId(Long nivelId);

    List<Leccion> findByIdiomaIdAndNivelId(Long idiomaId, Long nivelId);
}
