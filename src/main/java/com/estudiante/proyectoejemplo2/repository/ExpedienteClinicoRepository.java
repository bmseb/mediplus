package com.estudiante.proyectoejemplo2.repository;

import com.estudiante.proyectoejemplo2.model.ExpedienteClinico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpedienteClinicoRepository extends JpaRepository<ExpedienteClinico, Integer> {

}