package com.estudiante.proyectoejemplo2.controller;

import com.estudiante.proyectoejemplo2.model.Auditoria;
import com.estudiante.proyectoejemplo2.model.Medico;
import com.estudiante.proyectoejemplo2.repository.AuditoriaRepository;
import com.estudiante.proyectoejemplo2.repository.EspecialidadRepository;
import com.estudiante.proyectoejemplo2.repository.MedicoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class MedicoController {

    private final MedicoRepository medicoRepository;
    private final EspecialidadRepository especialidadRepository;
    private final AuditoriaRepository auditoriaRepository;

    public MedicoController(MedicoRepository medicoRepository,
                            EspecialidadRepository especialidadRepository,
                            AuditoriaRepository auditoriaRepository) {

        this.medicoRepository = medicoRepository;
        this.especialidadRepository = especialidadRepository;
        this.auditoriaRepository = auditoriaRepository;
    }

    @GetMapping("/medicos")
    public String listarMedicos(Model model){

        model.addAttribute("medicos", medicoRepository.findAll());

        return "medicos";
    }

    @GetMapping("/medicos/nuevo")
    public String nuevoMedico(Model model){

        model.addAttribute("medico", new Medico());
        model.addAttribute("especialidades", especialidadRepository.findAll());

        return "form-medico";
    }

    @PostMapping("/medicos/guardar")
    public String guardarMedico(@ModelAttribute Medico medico){

        boolean esNuevo = (medico.getIdMedico() == null);

        medicoRepository.save(medico);

        Auditoria auditoria = new Auditoria();

        auditoria.setUsuario("Administrador");
        auditoria.setTablaAfectada("Medicos");
        auditoria.setAccion(esNuevo ? "INSERT" : "UPDATE");
        auditoria.setDescripcion(
                esNuevo
                        ? "Se registró el médico " + medico.getNombre()
                        : "Se actualizó el médico " + medico.getNombre()
        );
        auditoria.setFecha(LocalDateTime.now());

        auditoriaRepository.save(auditoria);

        return "redirect:/medicos";
    }

    @GetMapping("/medicos/editar/{id}")
    public String editarMedico(@PathVariable Integer id, Model model){

        Medico medico = medicoRepository.findById(id).orElse(null);

        if(medico == null){
            return "redirect:/medicos";
        }

        model.addAttribute("medico", medico);
        model.addAttribute("especialidades", especialidadRepository.findAll());

        return "form-medico";
    }

    @GetMapping("/medicos/eliminar/{id}")
    public String eliminarMedico(@PathVariable Integer id){

        Medico medico = medicoRepository.findById(id).orElse(null);

        if(medico != null){

            Auditoria auditoria = new Auditoria();

            auditoria.setUsuario("Administrador");
            auditoria.setTablaAfectada("Medicos");
            auditoria.setAccion("DELETE");
            auditoria.setDescripcion("Se eliminó el médico " + medico.getNombre());
            auditoria.setFecha(LocalDateTime.now());

            auditoriaRepository.save(auditoria);
        }

        medicoRepository.deleteById(id);

        return "redirect:/medicos";
    }

}