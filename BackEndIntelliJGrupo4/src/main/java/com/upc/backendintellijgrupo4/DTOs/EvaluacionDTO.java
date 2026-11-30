package com.upc.backendintellijgrupo4.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionDTO {

    private Long id;

    @NotNull(message = "La lección es obligatoria")
    private Long leccionId;

    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    private Integer cantidadPreguntas;

    private Integer duracionMin;
}