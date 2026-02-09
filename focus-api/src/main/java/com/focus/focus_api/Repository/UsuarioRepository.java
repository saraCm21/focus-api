package com.focus.focus_api.Repository;
import com.focus.focus_api.Model.Usuario;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    /**
     * Finds a Usuario by its usuario field.
     *
     * @param usuario the usuario (username) to search for
     * @return an Optional containing the Usuario if found
     */
    Optional<Usuario> findByUsuario(String usuario);

    /**
     * Finds a Usuario by its correo field.
     *
     * @param correo the correo (email) to search for
     * @return an Optional containing the Usuario if found
     */
    Optional<Usuario> findByCorreo(String correo);

    /**
     * Finds a Usuario by its usuario or correo field.
     *
     * @param usuario the usuario (username) to search for
     * @param correo the correo (email) to search for
     * @return an Optional containing the Usuario if found
     */
    Optional<Usuario> findByUsuarioOrCorreo(String usuario, String correo);


}
