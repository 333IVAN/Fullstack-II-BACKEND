package com.kiwi.service_auth.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String rut;
    private String dv;
    private String pnombre;
    private String snombre;
    private String appaterno;
    private String apmaterno;
    private String telefono;
    private String correo;
    private String contrasena;
}
