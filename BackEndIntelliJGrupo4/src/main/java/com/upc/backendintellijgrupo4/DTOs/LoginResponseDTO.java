package com.upc.backendintellijgrupo4.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {

    private String token;

    private String correo;

    private String rol;

    // Id del usuario, para que el frontend no tenga que listar todos los usuarios
    private Long id;
}
