package com.saberpro.controller;

import com.saberpro.model.Usuario;
import com.saberpro.repository.UsuarioRepository;
import com.saberpro.repository.EstudianteRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    private boolean validarSesion(HttpSession session) {
        Usuario u = (Usuario) session.getAttribute("usuario");
        return u != null && u.getRol().equals("ADMIN");
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        model.addAttribute("usuarios", usuarioRepository.findAll());
        model.addAttribute("totalEstudiantes", estudianteRepository.count());
        return "admin";
    }

    @GetMapping("/nuevo-usuario")
    public String nuevoUsuarioForm(HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        model.addAttribute("usuario", new Usuario());
        return "admin";
    }

    @PostMapping("/guardar-usuario")
    public String guardarUsuario(@ModelAttribute Usuario usuario, HttpSession session) {
        if (!validarSesion(session)) return "redirect:/login";
        usuarioRepository.save(usuario);
        return "redirect:/admin";
    }

    @GetMapping("/eliminar-usuario/{id}")
    public String eliminarUsuario(@PathVariable Long id, HttpSession session) {
        if (!validarSesion(session)) return "redirect:/login";
        usuarioRepository.deleteById(id);
        return "redirect:/admin";
    }
}