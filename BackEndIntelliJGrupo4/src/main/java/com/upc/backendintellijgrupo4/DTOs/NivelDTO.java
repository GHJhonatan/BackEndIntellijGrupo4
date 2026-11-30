package com.upc.backendintellijgrupo4.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class NivelDTO {

    private Long id;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    private Integer orden;
}
