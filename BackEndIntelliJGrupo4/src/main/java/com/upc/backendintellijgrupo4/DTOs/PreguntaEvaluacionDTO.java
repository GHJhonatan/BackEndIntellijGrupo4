package com.upc.backendintellijgrupo4.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PreguntaEvaluacionDTO {

    private Long id;
    @NotNull(message = "La evaluación es obligatoria")
    private Long evaluacionId;
    @NotBlank(message = "El enunciado es obligatorio")
    private String enunciado;
    private String tipo;
    private String respuestaCorrecta;
}