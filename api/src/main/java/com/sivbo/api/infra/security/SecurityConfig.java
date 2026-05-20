package com.sivbo.api.infra.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                // 1. Defensa Web: Desactivamos CSRF porque usaremos autenticación por Token (Stateless)
                .csrf(csrf -> csrf.disable())

                // 2. Política de Sesión: Indicamos explícitamente que no guarde el estado del usuario en memoria
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 3. Reglas de Autorización Base
                .authorizeHttpRequests(req -> {
                    // Permitimos acceso al login, errores y REGISTRO DE USUARIOS
                    req.requestMatchers("/api/v1/auth/login").permitAll();
                    req.requestMatchers("/error").permitAll();
                    req.requestMatchers("/api/v1/usuarios").permitAll(); // <-- ¡Añade esta línea!

                    // Cualquier otra petición obligará a estar autenticado
                    req.anyRequest().authenticated();
                })
                .build();
    }

    // Bean para el Cifrado Robusto exigido en tu rúbrica
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public org.springframework.security.authentication.AuthenticationManager authenticationManager(
            org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}