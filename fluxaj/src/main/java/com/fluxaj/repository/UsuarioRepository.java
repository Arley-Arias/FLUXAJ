package com.fluxaj.repository; // Asegúrate de que coincida con tu carpeta

import com.fluxaj.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Este método mágico buscará al usuario por su correo de Google
    Optional<Usuario> findByEmail(String email);
}
