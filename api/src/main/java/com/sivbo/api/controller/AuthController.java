package com.sivbo.api.controller;

import com.sivbo.api.domain.Usuario;
import com.sivbo.api.dto.LoginRequest;
import com.sivbo.api.infra.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<?> iniciarSesion(@RequestBody LoginRequest request) {
        try {
            // Empaquetamos las credenciales
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());

            // Intentamos autenticar
            Authentication usuarioAutenticado = authenticationManager.authenticate(authToken);

            // Generamos token
            String jwtToken = tokenService.generarToken((Usuario) usuarioAutenticado.getPrincipal());

            return ResponseEntity.ok(jwtToken);

        } catch (Exception e) {
            // 1. Imprimimos el error rojo detallado en la consola de IntelliJ
            e.printStackTrace();

            // 2. Te mostramos el mensaje exacto en Insomnia en lugar del 403 mudo
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Fallo el login por: " + e.getMessage());
        }
    }
}