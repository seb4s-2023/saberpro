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
@RequestMapping("/docente")
public class DocenteController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private ResultadoRepository resultadoRepository;

    private boolean validarSesion(HttpSession session) {
        Usuario u = (Usuario) session.getAttribute("usuario");
        return u != null && u.getRol().equals("DOCENTE");
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        model.addAttribute("totalEstudiantes", estudianteRepository.count());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        return "docente";
    }

    @GetMapping("/buscar-cedula")
    public String buscarPorCedula(@RequestParam(required = false) String cedula,
                                   HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        model.addAttribute("totalEstudiantes", estudianteRepository.count());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        model.addAttribute("cedulaBuscada", cedula);

        if (cedula != null && !cedula.isBlank()) {
            var resultado = estudianteRepository.findByNumeroDocumento(cedula);
            if (resultado.isPresent()) {
                Estudiante e = resultado.get();
                model.addAttribute("estudianteBuscado", e);
                model.addAttribute("resultadosBuscado", resultadoRepository.findByEstudiante(e));
            } else {
                model.addAttribute("errorBusqueda", "No se encontró ningún estudiante con el documento: " + cedula);
            }
        }
        return "docente";
    }

    @GetMapping("/buscar-facultad")
    public String buscarPorFacultad(@RequestParam(required = false) String facultad,
                                     HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        model.addAttribute("totalEstudiantes", estudianteRepository.count());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        return "docente";
    }
}