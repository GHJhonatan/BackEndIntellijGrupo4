package com.upc.backendintellijgrupo4.Exceptions;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private int codigo;

    private String mensaje;

    private LocalDateTime fecha;
}
