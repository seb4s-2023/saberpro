package com.saberpro.controller;

import com.saberpro.model.Usuario;
import com.saberpro.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session, Model model) {
        try {
            Optional<Usuario> opt = usuarioRepository.findByEmail(email);
            if (!opt.isPresent()) {
                model.addAttribute("error", "Usuario no encontrado");
                return "login";
            }
            Usuario u = opt.get();
            if (!u.getPassword().equals(password)) {
                model.addAttribute("error", "Contrasena incorrecta");
                return "login";
            }
            session.setAttribute("usuario", u);
            switch (u.getRol()) {
                case "ADMIN":       return "redirect:/admin";
                case "COORDINADOR": return "redirect:/coordinador";
                case "DOCENTE":     return "redirect:/docente";
                case "ESTUDIANTE":  return "redirect:/estudiante";
                default:
                    model.addAttribute("error", "Rol no reconocido");
                    return "login";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error: " + e.getMessage());
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}