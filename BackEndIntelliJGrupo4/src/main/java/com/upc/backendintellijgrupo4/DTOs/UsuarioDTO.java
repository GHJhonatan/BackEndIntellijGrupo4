package com.upc.backendintellijgrupo4.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    private Long id;

    @NotBlank(message = "Los nombres son obligatorios")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    private String apellidos;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    private String correo;

    // En el registro es obligatoria; en el PUT es opcional (si no se envía se conserva la actual)
    @NotBlank(message = "La contraseña es obligatoria")
    private String passwordHash;

    @NotNull(message = "El rol es obligatorio")
    private Long rolId;

    private String estado;
}
