package com.estudiante.proyectoejemplo2.controller;

import com.estudiante.proyectoejemplo2.model.Usuario;
import com.estudiante.proyectoejemplo2.repository.AuditoriaRepository;
import com.estudiante.proyectoejemplo2.repository.UsuarioRepository;
import com.estudiante.proyectoejemplo2.service.CorreoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InicioController {

    private final UsuarioRepository usuarioRepository;
    private final AuditoriaRepository auditoriaRepository;
    private final CorreoService correoService;

    public InicioController(UsuarioRepository usuarioRepository,
                            AuditoriaRepository auditoriaRepository,
                            CorreoService correoService) {

        this.usuarioRepository = usuarioRepository;
        this.auditoriaRepository = auditoriaRepository;
        this.correoService = correoService;
    }

    @GetMapping("/")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String iniciarSesion(@RequestParam String usuario,
                                @RequestParam String contrasena,
                                HttpSession session) {

        Usuario usuarioEncontrado =
                usuarioRepository.findByUsuarioAndContrasena(usuario, contrasena);

        if (usuarioEncontrado != null) {

            session.setAttribute("usuarioLoguedo", usuarioEncontrado);

            if (usuarioEncontrado.getIdRol() == 1) {
                return "redirect:/admin";
            }

            if (usuarioEncontrado.getIdRol() == 2) {
                return "redirect:/pacientes";
            }

            if (usuarioEncontrado.getIdRol() == 3) {
                return "redirect:/principal";
            }

            return "redirect:/principal";

        } else {
            return "redirect:/";
        }
    }

    @GetMapping("/principal")
    public String principal() {
        return "principal";
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro";
    }

    @PostMapping("/guardar-usuario")
    public String guardarUsuario(
            @RequestParam String nombre,
            @RequestParam String correo,
            @RequestParam String usuario,
            @RequestParam String contrasena,
            @RequestParam String tipoUsuario) {

        Usuario nuevoUsuario = new Usuario();

        nuevoUsuario.setNombreCompleto(nombre);
        nuevoUsuario.setCorreo(correo);
        nuevoUsuario.setUsuario(usuario);
        nuevoUsuario.setContrasena(contrasena);
        nuevoUsuario.setIdRol(Integer.parseInt(tipoUsuario));
        nuevoUsuario.setEstado(true);

        usuarioRepository.save(nuevoUsuario);

        return "redirect:/";
    }

    @GetMapping("/admin")
    public String admin(HttpSession session) {

        if (session.getAttribute("usuarioLoguedo") == null) {
            return "redirect:/";
        }

        return "admin";
    }

    @GetMapping("/perfil")
    public String perfil(HttpSession session, Model model) {

        Usuario usuario =
                (Usuario) session.getAttribute("usuarioLoguedo");

        if (usuario == null) {
            return "redirect:/";
        }

        model.addAttribute("usuario", usuario);

        return "perfil";
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }

    @GetMapping("/auditoria")
    public String auditoria(Model model) {

        model.addAttribute(
                "auditorias",
                auditoriaRepository.findAll());

        return "auditoria";
    }

    @GetMapping("/correo")
    public String correo() {
        return "correo";
    }

    @PostMapping("/correo/enviar")
    public String enviarCorreo(@RequestParam String correo,
                               @RequestParam String asunto,
                               @RequestParam String mensaje) {

        System.out.println(correo);
        System.out.println(asunto);
        System.out.println(mensaje);

        correoService.enviarCorreo(correo, asunto, mensaje);

        return "redirect:/correo";
    }

}