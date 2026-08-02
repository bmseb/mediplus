package com.estudiante.proyectoejemplo2.controller;

import com.estudiante.proyectoejemplo2.model.Auditoria;
import com.estudiante.proyectoejemplo2.model.Paciente;
import com.estudiante.proyectoejemplo2.repository.AuditoriaRepository;
import com.estudiante.proyectoejemplo2.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class PacienteController {

    private final PacienteRepository pacienteRepository;
    private final AuditoriaRepository auditoriaRepository;

    public PacienteController(PacienteRepository pacienteRepository,
                              AuditoriaRepository auditoriaRepository) {

        this.pacienteRepository = pacienteRepository;
        this.auditoriaRepository = auditoriaRepository;
    }

    @GetMapping("/pacientes")
    public String listarPacientes(Model model){

        model.addAttribute("pacientes", pacienteRepository.findAll());

        return "pacientes";
    }

    @PostMapping("/pacientes/guardar")
    public String guardarPaciente(@ModelAttribute Paciente paciente){

        boolean esNuevo = (paciente.getIdPaciente() == null);

        pacienteRepository.save(paciente);

        Auditoria auditoria = new Auditoria();

        auditoria.setUsuario("Administrador");
        auditoria.setTablaAfectada("Pacientes");
        auditoria.setAccion(esNuevo ? "INSERT" : "UPDATE");
        auditoria.setDescripcion(
                esNuevo
                        ? "Se registró el paciente " + paciente.getNombre()
                        : "Se actualizó el paciente " + paciente.getNombre()
        );
        auditoria.setFecha(LocalDateTime.now());

        auditoriaRepository.save(auditoria);

        return "redirect:/pacientes";
    }

    @GetMapping("/pacientes/nuevo")
    public String nuevoPaciente(Model model) {

        model.addAttribute("paciente", new Paciente());

        return "form-paciente";
    }

    @GetMapping("/pacientes/editar/{id}")
    public String editarPaciente(@PathVariable Integer id, Model model) {

        Paciente paciente = pacienteRepository.findById(id).orElse(null);

        if (paciente == null) {
            return "redirect:/pacientes";
        }

        model.addAttribute("paciente", paciente);

        return "form-paciente";
    }

    @GetMapping("/pacientes/eliminar/{id}")
    public String eliminarPaciente(@PathVariable Integer id){

        Paciente paciente = pacienteRepository.findById(id).orElse(null);

        if (paciente != null) {

            Auditoria auditoria = new Auditoria();

            auditoria.setUsuario("Administrador");
            auditoria.setTablaAfectada("Pacientes");
            auditoria.setAccion("DELETE");
            auditoria.setDescripcion("Se eliminó el paciente " + paciente.getNombre());
            auditoria.setFecha(LocalDateTime.now());

            auditoriaRepository.save(auditoria);
        }

        pacienteRepository.deleteById(id);

        return "redirect:/pacientes";
    }
}