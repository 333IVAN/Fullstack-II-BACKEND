package com.kiwi.service_usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegistroUsuarioRequest {

    @NotBlank
    @Size(min = 7, max = 8)
    private String rut;

    @NotBlank
    @Size(min = 1, max = 1)
    private String dv;

    @NotBlank
    private String pnombre;

    private String snombre;

    @NotBlank
    private String appaterno;

    private String apmaterno;

    @NotBlank
    @Size(min = 8, max = 14)
    private String telefono;

    @NotBlank
    @Email
    private String correo;
}
