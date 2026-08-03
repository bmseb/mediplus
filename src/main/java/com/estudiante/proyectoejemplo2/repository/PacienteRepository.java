package com.estudiante.proyectoejemplo2.repository;

import com.estudiante.proyectoejemplo2.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {

}