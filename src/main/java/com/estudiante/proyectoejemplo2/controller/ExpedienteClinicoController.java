package com.estudiante.proyectoejemplo2.controller;

import com.estudiante.proyectoejemplo2.model.Auditoria;
import com.estudiante.proyectoejemplo2.model.ExpedienteClinico;
import com.estudiante.proyectoejemplo2.repository.AuditoriaRepository;
import com.estudiante.proyectoejemplo2.repository.ExpedienteClinicoRepository;
import com.estudiante.proyectoejemplo2.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class ExpedienteClinicoController {

    private final ExpedienteClinicoRepository expedienteClinicoRepository;
    private final PacienteRepository pacienteRepository;
    private final AuditoriaRepository auditoriaRepository;

    public ExpedienteClinicoController(
            ExpedienteClinicoRepository expedienteClinicoRepository,
            PacienteRepository pacienteRepository,
            AuditoriaRepository auditoriaRepository) {

        this.expedienteClinicoRepository = expedienteClinicoRepository;
        this.pacienteRepository = pacienteRepository;
        this.auditoriaRepository = auditoriaRepository;
    }

    @GetMapping("/expedientes")
    public String listarExpedientes(Model model) {

        model.addAttribute("expedientes", expedienteClinicoRepository.findAll());

        return "expedientes";
    }

    @GetMapping("/expedientes/nuevo")
    public String nuevoExpediente(Model model) {

        model.addAttribute("expediente", new ExpedienteClinico());
        model.addAttribute("pacientes", pacienteRepository.findAll());

        return "form-expediente";
    }

    @PostMapping("/expedientes/guardar")
    public String guardarExpediente(@ModelAttribute ExpedienteClinico expediente) {

        boolean esNuevo = (expediente.getIdExpediente() == null);

        expedienteClinicoRepository.save(expediente);

        Auditoria auditoria = new Auditoria();

        auditoria.setUsuario("Administrador");
        auditoria.setTablaAfectada("Expedientes");
        auditoria.setAccion(esNuevo ? "INSERT" : "UPDATE");

        String paciente = expediente.getPaciente().getNombre();

        auditoria.setDescripcion(
                esNuevo
                        ? "Se registró un expediente clínico para " + paciente
                        : "Se actualizó el expediente clínico de " + paciente
        );

        auditoria.setFecha(LocalDateTime.now());

        auditoriaRepository.save(auditoria);

        return "redirect:/expedientes";
    }

    @GetMapping("/expedientes/editar/{id}")
    public String editarExpediente(@PathVariable Integer id, Model model) {

        ExpedienteClinico expediente = expedienteClinicoRepository.findById(id).orElse(null);

        if (expediente == null) {
            return "redirect:/expedientes";
        }

        model.addAttribute("expediente", expediente);
        model.addAttribute("pacientes", pacienteRepository.findAll());

        return "form-expediente";
    }

    @GetMapping("/expedientes/eliminar/{id}")
    public String eliminarExpediente(@PathVariable Integer id) {

        ExpedienteClinico expediente = expedienteClinicoRepository.findById(id).orElse(null);

        if (expediente != null) {

            Auditoria auditoria = new Auditoria();

            auditoria.setUsuario("Administrador");
            auditoria.setTablaAfectada("Expedientes");
            auditoria.setAccion("DELETE");

            String paciente = expediente.getPaciente().getNombre();

            auditoria.setDescripcion(
                    "Se eliminó el expediente clínico de " + paciente
            );

            auditoria.setFecha(LocalDateTime.now());

            auditoriaRepository.save(auditoria);
        }

        expedienteClinicoRepository.deleteById(id);

        return "redirect:/expedientes";
    }

}