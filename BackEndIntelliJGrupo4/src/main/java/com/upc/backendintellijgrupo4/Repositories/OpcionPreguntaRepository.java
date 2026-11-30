package com.upc.backendintellijgrupo4.Repositories;

import com.upc.backendintellijgrupo4.Entities.OpcionPregunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OpcionPreguntaRepository extends JpaRepository<OpcionPregunta, Long> {

    List<OpcionPregunta> findByPreguntaId(Long preguntaId);
}
