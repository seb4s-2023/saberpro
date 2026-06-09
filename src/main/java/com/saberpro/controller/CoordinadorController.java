package com.saberpro.controller;

import com.saberpro.model.Estudiante;
import com.saberpro.model.Resultado;
import com.saberpro.model.Usuario;
import com.saberpro.repository.EstudianteRepository;
import com.saberpro.repository.ResultadoRepository;
import com.saberpro.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/coordinador")
public class CoordinadorController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private ResultadoRepository resultadoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private boolean validarSesion(HttpSession session) {
        Usuario u = (Usuario) session.getAttribute("usuario");
        return u != null && u.getRol().equals("COORDINADOR");
    }

    private String calcularNivel(Integer puntaje) {
        if (puntaje == null) return "-";
        if (puntaje >= 191 && puntaje <= 300) return "Nivel 4";
        if (puntaje >= 156 && puntaje <= 190) return "Nivel 3";
        if (puntaje >= 126 && puntaje <= 155) return "Nivel 2";
        if (puntaje >= 0   && puntaje <= 125) return "Nivel 1";
        return "Error";
    }

    private String calcularNivelIngles(Integer puntaje) {
        if (puntaje == null) return "-";
        if (puntaje >= 191) return "B+";
        if (puntaje >= 156) return "B1";
        if (puntaje >= 126) return "A2";
        if (puntaje >= 100) return "A1";
        return "A-";
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";

        List<Estudiante> todos = estudianteRepository.findAll();
        long conReciboPendiente = todos.stream()
                .filter(e -> "PENDIENTE".equals(e.getEstadoRecibo()))
                .count();

        model.addAttribute("estudiantes", todos);
        model.addAttribute("totalEstudiantes", estudianteRepository.count());
        model.addAttribute("totalAprobados", estudianteRepository.countByAprobado(true));
        model.addAttribute("totalPendientes", estudianteRepository.countByAprobado(false));
        model.addAttribute("conReciboPendiente", conReciboPendiente);
        model.addAttribute("estudiante", new Estudiante());
        return "coordinador";
    }

    @PostMapping("/guardar-estudiante")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante,
                                    @RequestParam(required = false) String password,
                                    HttpSession session) {
        if (!validarSesion(session)) return "redirect:/login";
        estudianteRepository.save(estudiante);

        if (estudiante.getCorreo() != null && !estudiante.getCorreo().isEmpty()
                && password != null && !password.isEmpty()) {
            Usuario usuario = new Usuario();
            usuario.setNombre(estudiante.getPrimerNombre() + " " + estudiante.getPrimerApellido());
            usuario.setEmail(estudiante.getCorreo());
            usuario.setPassword(password);
            usuario.setRol("ESTUDIANTE");
            usuarioRepository.save(usuario);
        }
        return "redirect:/coordinador";
    }

    @GetMapping("/editar-estudiante/{id}")
    public String editarEstudiante(@PathVariable Long id, HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        model.addAttribute("estudiante", estudianteRepository.findById(id).orElse(new Estudiante()));
        return "coordinador";
    }

    @GetMapping("/eliminar-estudiante/{id}")
    public String eliminarEstudiante(@PathVariable Long id, HttpSession session) {
        if (!validarSesion(session)) return "redirect:/login";
        estudianteRepository.deleteById(id);
        return "redirect:/coordinador";
    }

    @GetMapping("/aprobar/{id}")
    public String aprobarEstudiante(@PathVariable Long id, HttpSession session) {
        if (!validarSesion(session)) return "redirect:/login";
        Estudiante e = estudianteRepository.findById(id).orElse(null);
        if (e != null) {
            e.setAprobado(true);
            e.setEstadoRecibo("APROBADO");
            estudianteRepository.save(e);
        }
        return "redirect:/coordinador";
    }

    @GetMapping("/ingresar-notas/{id}")
    public String ingresarNotasForm(@PathVariable Long id, HttpSession session, Model model) {
        if (!validarSesion(session)) return "redirect:/login";
        Estudiante e = estudianteRepository.findById(id).orElse(null);
        if (e == null) return "redirect:/coordinador";

        List<Resultado> resultados = resultadoRepository.findByEstudiante(e);
        Resultado resultado = resultados.isEmpty() ? new Resultado() : resultados.get(0);

        List<Estudiante> todos = estudianteRepository.findAll();
        long conReciboPendiente = todos.stream()
                .filter(est -> "PENDIENTE".equals(est.getEstadoRecibo())).count();

        model.addAttribute("estudiantes", todos);
        model.addAttribute("totalEstudiantes", estudianteRepository.count());
        model.addAttribute("totalAprobados", estudianteRepository.countByAprobado(true));
        model.addAttribute("totalPendientes", estudianteRepository.countByAprobado(false));
        model.addAttribute("conReciboPendiente", conReciboPendiente);
        model.addAttribute("estudianteSeleccionado", e);
        model.addAttribute("resultado", resultado);
        model.addAttribute("mostrarFormNotas", true);
        return "coordinador";
    }

    // -------------------------------------------------------
    // Guardar notas — todos los campos opcionales para evitar
    // excepciones si alguno llega vacio desde el formulario
    // -------------------------------------------------------
    @PostMapping("/guardar-notas/{estudianteId}")
    public String guardarNotas(@PathVariable Long estudianteId,
                               @RequestParam(required = false) String numeroRegistro,
                               @RequestParam(required = false) Integer puntaje,
                               @RequestParam(required = false) Integer comunicacionEscrita,
                               @RequestParam(required = false) Integer razonamientoCuantitativo,
                               @RequestParam(required = false) Integer lecturaCritica,
                               @RequestParam(required = false) Integer competenciasCiudadanas,
                               @RequestParam(required = false) Integer ingles,
                               @RequestParam(required = false) Integer formulacionProyectos,
                               @RequestParam(required = false) Integer pensamientoCientifico,
                               @RequestParam(required = false) Integer disenoSoftware,
                               HttpSession session) {
        if (!validarSesion(session)) return "redirect:/login";

        System.out.println("=== GUARDAR NOTAS === id=" + estudianteId
            + " puntaje=" + puntaje + " ce=" + comunicacionEscrita
            + " rc=" + razonamientoCuantitativo + " lc=" + lecturaCritica
            + " cc=" + competenciasCiudadanas + " ing=" + ingles
            + " fp=" + formulacionProyectos + " pc=" + pensamientoCientifico
            + " ds=" + disenoSoftware);

        Estudiante e = estudianteRepository.findById(estudianteId).orElse(null);
        if (e == null) {
            System.out.println("=== ERROR: estudiante no encontrado id=" + estudianteId);
            return "redirect:/coordinador";
        }

        List<Resultado> existentes = resultadoRepository.findByEstudiante(e);
        Resultado r = existentes.isEmpty() ? new Resultado() : existentes.get(0);

        r.setEstudiante(e);
        r.setNumeroRegistro(numeroRegistro);

        r.setPuntaje(puntaje);
        r.setPuntajeNivel(calcularNivel(puntaje));

        r.setComunicacionEscrita(comunicacionEscrita);
        r.setComunicacionEscritaNivel(calcularNivel(comunicacionEscrita));

        r.setRazonamientoCuantitativo(razonamientoCuantitativo);
        r.setRazonamientoCuantitativoNivel(calcularNivel(razonamientoCuantitativo));

        r.setLecturaCritica(lecturaCritica);
        r.setLecturaCriticaNivel(calcularNivel(lecturaCritica));

        r.setCompetenciasCiudadanas(competenciasCiudadanas);
        r.setCompetenciasCiudadanasNivel(calcularNivel(competenciasCiudadanas));

        r.setIngles(ingles);
        r.setInglesNivel(calcularNivel(ingles));
        r.setNivelIngles(calcularNivelIngles(ingles));

        r.setFormulacionProyectos(formulacionProyectos);
        r.setFormulacionProyectosNivel(calcularNivel(formulacionProyectos));

        r.setPensamientoCientifico(pensamientoCientifico);
        r.setPensamientoCientificoNivel(calcularNivel(pensamientoCientifico));

        r.setDisenoSoftware(disenoSoftware);
        r.setDisenoSoftwareNivel(calcularNivel(disenoSoftware));

        System.out.println("=== GUARDANDO resultado para estudiante: " + e.getPrimerNombre());
        resultadoRepository.save(r);
        System.out.println("=== GUARDADO OK, id resultado: " + r.getId());

        return "redirect:/coordinador";
    }
}