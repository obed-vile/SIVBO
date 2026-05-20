package com.sivbo.api.service;

import com.sivbo.api.domain.Rol;
import com.sivbo.api.domain.Usuario;
import com.sivbo.api.dto.UsuarioRegistroRequest;
import com.sivbo.api.repository.RolRepository;
import com.sivbo.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Traemos tu fábrica de encriptación

    @Transactional
    public Usuario registrarUsuario(UsuarioRegistroRequest request) {
        // 1. Verificamos que el rol exista
        Rol rol = rolRepository.findById(request.getIdRol())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado."));

        // 2. ¡AQUÍ ESTÁ LA MAGIA! Encriptamos la clave plana automáticamente
        String hashPassword = passwordEncoder.encode(request.getPassword());

        // 3. Armamos el usuario con el Hash, NUNCA con la clave original
        Usuario nuevoUsuario = Usuario.builder()
                .username(request.getUsername())
                .passwordHash(hashPassword)
                .rol(rol)
                .estado(true)
                .build();

        // 4. Se lo mandamos a MySQL ya procesado
        return usuarioRepository.save(nuevoUsuario);
    }
}