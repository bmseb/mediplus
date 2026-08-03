package com.estudiante.proyectoejemplo2.controller;

import com.estudiante.proyectoejemplo2.model.Auditoria;
import com.estudiante.proyectoejemplo2.model.CitaMedica;
import com.estudiante.proyectoejemplo2.repository.AuditoriaRepository;
import com.estudiante.proyectoejemplo2.repository.CitaMedicaRepository;
import com.estudiante.proyectoejemplo2.repository.MedicoRepository;
import com.estudiante.proyectoejemplo2.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class CitaMedicaController {

    private final CitaMedicaRepository citaMedicaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final AuditoriaRepository auditoriaRepository;

    public CitaMedicaController(CitaMedicaRepository citaMedicaRepository,
                                PacienteRepository pacienteRepository,
                                MedicoRepository medicoRepository,
                                AuditoriaRepository auditoriaRepository) {

        this.citaMedicaRepository = citaMedicaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.auditoriaRepository = auditoriaRepository;
    }

    @GetMapping("/citas")
    public String listarCitas(Model model) {

        model.addAttribute("citas", citaMedicaRepository.findAll());

        return "citas";
    }

    @GetMapping("/citas/nueva")
    public String nuevaCita(Model model) {

        model.addAttribute("cita", new CitaMedica());
        model.addAttribute("pacientes", pacienteRepository.findAll());
        model.addAttribute("medicos", medicoRepository.findAll());

        return "form-cita";
    }

    @PostMapping("/citas/guardar")
    public String guardarCita(@ModelAttribute CitaMedica cita) {

        boolean esNueva = (cita.getIdCita() == null);

        citaMedicaRepository.save(cita);

        Auditoria auditoria = new Auditoria();

        auditoria.setUsuario("Administrador");
        auditoria.setTablaAfectada("Citas");
        auditoria.setAccion(esNueva ? "INSERT" : "UPDATE");

        String paciente = cita.getPaciente().getNombre();
        String medico = cita.getMedico().getNombre();

        auditoria.setDescripcion(
                esNueva
                        ? "Se registró una cita para " + paciente + " con el Dr. " + medico
                        : "Se actualizó una cita para " + paciente + " con el Dr. " + medico
        );

        auditoria.setFecha(LocalDateTime.now());

        auditoriaRepository.save(auditoria);

        return "redirect:/citas";
    }

    @GetMapping("/citas/editar/{id}")
    public String editarCita(@PathVariable Integer id, Model model) {

        CitaMedica cita = citaMedicaRepository.findById(id).orElse(null);

        if (cita == null) {
            return "redirect:/citas";
        }

        model.addAttribute("cita", cita);
        model.addAttribute("pacientes", pacienteRepository.findAll());
        model.addAttribute("medicos", medicoRepository.findAll());

        return "form-cita";
    }

    @GetMapping("/citas/eliminar/{id}")
    public String eliminarCita(@PathVariable Integer id) {

        CitaMedica cita = citaMedicaRepository.findById(id).orElse(null);

        if (cita != null) {

            Auditoria auditoria = new Auditoria();

            auditoria.setUsuario("Administrador");
            auditoria.setTablaAfectada("Citas");
            auditoria.setAccion("DELETE");

            String paciente = cita.getPaciente().getNombre();
            String medico = cita.getMedico().getNombre();

            auditoria.setDescripcion(
                    "Se eliminó la cita de " + paciente + " con el Dr. " + medico
            );

            auditoria.setFecha(LocalDateTime.now());

            auditoriaRepository.save(auditoria);
        }

        citaMedicaRepository.deleteById(id);

        return "redirect:/citas";
    }

}