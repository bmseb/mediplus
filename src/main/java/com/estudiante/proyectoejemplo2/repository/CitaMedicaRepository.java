package com.estudiante.proyectoejemplo2.repository;

import com.estudiante.proyectoejemplo2.model.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Integer> {

}