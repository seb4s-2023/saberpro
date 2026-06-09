package com.saberpro.controller;

import com.saberpro.model.Estudiante;
import com.saberpro.model.Usuario;
import com.saberpro.repository.EstudianteRepository;
import com.saberpro.repository.ResultadoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private ResultadoRepository resultadoRepository;

    private boolean validarSesion(HttpSession session) {
        Usuario u = (Usuario) session.getAttribute("usuario");
        return u != null && u.getRol().equals("ESTUDIANTE");
    }

    // Obtiene el estudiante desde la sesion usando el correo del usuario
    private Estudiante obtenerEstudiante(HttpSession session) {
        Usuario u = (Usuario) session.getAttribute("usuario");
        if (u == null) return null;
        return estudianteRepository.findByCorreo(u.getEmail()).orElse(null);
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        Estudiante e = obtenerEstudiante(session);
        if (e != null) {
            model.addAttribute("estudiante", e);
            model.addAttribute("resultados", resultadoRepository.findByEstudiante(e));
        }
        return "estudiante";
    }

    // El estudiante registra el link de su recibo TYT
    @PostMapping("/subir-recibo")
    public String subirRecibo(@RequestParam("linkRecibo") String linkRecibo,
                              HttpSession session) {
        if (!validarSesion(session)) return "redirect:/login";
        Estudiante e = obtenerEstudiante(session);
        if (e == null) return "redirect:/login";

        if (linkRecibo != null && !linkRecibo.trim().isEmpty()) {
            e.setReciboTyt(linkRecibo.trim());
            e.setEstadoRecibo("PENDIENTE");
            estudianteRepository.save(e);
        }

        return "redirect:/estudiante";
    }
}