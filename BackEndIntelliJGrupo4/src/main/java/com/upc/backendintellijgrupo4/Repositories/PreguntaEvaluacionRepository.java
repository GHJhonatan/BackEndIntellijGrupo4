package com.upc.backendintellijgrupo4.Repositories;

import com.upc.backendintellijgrupo4.Entities.PreguntaEvaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreguntaEvaluacionRepository extends JpaRepository<PreguntaEvaluacion, Long> {

    List<PreguntaEvaluacion> findByEvaluacionId(Long evaluacionId);
}
