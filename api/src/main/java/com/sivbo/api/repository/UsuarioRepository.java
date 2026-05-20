package com.sivbo.api.repository;

import com.sivbo.api.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Método para buscar al usuario en la base de datos durante el login
    UserDetails findByUsername(String username);

}