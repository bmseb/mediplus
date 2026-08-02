package com.estudiante.proyectoejemplo2.controller;

import com.estudiante.proyectoejemplo2.repository.CitaMedicaRepository;
import com.estudiante.proyectoejemplo2.repository.ExpedienteClinicoRepository;
import com.estudiante.proyectoejemplo2.repository.MedicoRepository;
import com.estudiante.proyectoejemplo2.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReporteController {

    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final CitaMedicaRepository citaMedicaRepository;
    private final ExpedienteClinicoRepository expedienteClinicoRepository;

    public ReporteController(
            PacienteRepository pacienteRepository,
            MedicoRepository medicoRepository,
            CitaMedicaRepository citaMedicaRepository,
            ExpedienteClinicoRepository expedienteClinicoRepository) {

        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.citaMedicaRepository = citaMedicaRepository;
        this.expedienteClinicoRepository = expedienteClinicoRepository;
    }

    @GetMapping("/reportes")
    public String reportes(Model model) {

        model.addAttribute("totalPacientes", pacienteRepository.count());
        model.addAttribute("totalMedicos", medicoRepository.count());
        model.addAttribute("totalCitas", citaMedicaRepository.count());
        model.addAttribute("totalExpedientes", expedienteClinicoRepository.count());

        return "reportes";
    }

}