package com.estudiante.proyectoejemplo2.repository;

import com.estudiante.proyectoejemplo2.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Usuario findByUsuarioAndContrasena(String usuario, String contrasena);

}