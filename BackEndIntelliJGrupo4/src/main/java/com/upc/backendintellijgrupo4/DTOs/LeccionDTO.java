package com.upc.backendintellijgrupo4.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class LeccionDTO {

    private Long id;
    @NotNull(message = "El idioma es obligatorio")
    private Long idiomaId;
    @NotNull(message = "El nivel es obligatorio")
    private Long nivelId;
    @NotBlank(message = "El título es obligatorio")
    private String titulo;
    private String descripcion;
    private String tipoContenido;
    private String urlContenido;
    private Integer duracionMin;
    private Integer orden;
}
