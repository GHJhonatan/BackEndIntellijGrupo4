package com.upc.backendintellijgrupo4.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OpcionPreguntaDTO {

    private Long id;
    @NotNull(message = "La pregunta es obligatoria")
    private Long preguntaId;
    @NotBlank(message = "El texto de la alternativa es obligatorio")
    private String textoOpcion;
    private Boolean esCorrecta;
}