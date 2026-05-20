package com.sivbo.api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRegistroRequest {
    private String username;
    private String password;
    private Integer idRol;
}