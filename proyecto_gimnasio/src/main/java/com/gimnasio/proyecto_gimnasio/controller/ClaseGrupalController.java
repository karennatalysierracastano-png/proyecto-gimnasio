package com.gimnasio.proyecto_gimnasio.controller;

import com.gimnasio.proyecto_gimnasio.model.ClaseGrupal;
import com.gimnasio.proyecto_gimnasio.model.InscripcionClase;
import com.gimnasio.proyecto_gimnasio.model.Socio;
import com.gimnasio.proyecto_gimnasio.repository.ClaseGrupalRepository;
import com.gimnasio.proyecto_gimnasio.repository.InscripcionRepository;
import com.gimnasio.proyecto_gimnasio.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/clases") 
public class ClaseGrupalController {

    @Autowired
    private ClaseGrupalRepository claseRepo;

    @Autowired
    private SocioRepository socioRepo;

    @Autowired
    private InscripcionRepository inscripcionRepo;

    // ── Listar clases grupales (URL: GET /clases) ───────────────────────────
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clases", claseRepo.findAll());
        model.addAttribute("socios", socioRepo.findAll());
        return "clases/lista";
    }

    // ── Formulario: nueva clase (URL: GET /clases/nueva) ─────────────────────
    @GetMapping("/nueva") 
    public String formularioNueva(Model model) {
        model.addAttribute("clase", new ClaseGrupal());
        model.addAttribute("accion", "Registrar");
        return "clases/formulario";
    }

    // ── Guardar nueva clase (URL: POST /clases/guardar) ──────────────────────
    @PostMapping("/guardar") 
    public String guardar(@ModelAttribute ClaseGrupal clase, RedirectAttributes redirect) {
        if (clase.getCupoDisponible() == null) {
            clase.setCupoDisponible(clase.getCupoTotal());
        }
        claseRepo.save(clase);
        redirect.addFlashAttribute("mensaje", "Clase registrada correctamente.");
        return "redirect:/clases";
    }

    // ── Formulario: editar clase (URL: GET /clases/editar/{id}) ──────────────
    @GetMapping("/editar/{id}") 
    public String formularioEditar(@PathVariable Integer id, Model model) {
        ClaseGrupal clase = claseRepo.findById(id).orElse(null);
        if (clase == null) return "redirect:/clases";
        model.addAttribute("clase", clase);
        model.addAttribute("accion", "Actualizar");
        return "clases/formulario";
    }

    // ── Actualizar clase (URL: POST /clases/actualizar) ─────────────────────
    @PostMapping("/actualizar") 
    public String actualizar(@ModelAttribute ClaseGrupal clase, RedirectAttributes redirect) {
        claseRepo.save(clase);
        redirect.addFlashAttribute("mensaje", "Clase actualizada.");
        return "redirect:/clases";
    }

    // ── Eliminar clase (URL: GET /clases/eliminar/{id}) ──────────────────────
    @GetMapping("/eliminar/{id}") 
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
        claseRepo.deleteById(id);
        redirect.addFlashAttribute("mensaje", "Clase eliminada.");
        return "redirect:/clases";
    }

    // ── Inscribir un socio en una clase (URL: POST /clases/inscribir) ────────
    @PostMapping("/inscribir") 
    public String inscribir(@RequestParam Integer socioId,
                            @RequestParam Integer claseId,
                            RedirectAttributes redirect) {
        Optional<Socio> socioOpt = socioRepo.findById(socioId);
        Optional<ClaseGrupal> claseOpt = claseRepo.findById(claseId);

        if (socioOpt.isEmpty() || claseOpt.isEmpty()) {
            redirect.addFlashAttribute("error", "Socio o clase no encontrados.");
            return "redirect:/clases";
        }

        Socio socio = socioOpt.get();
        ClaseGrupal clase = claseOpt.get();

        if (inscripcionRepo.existsBySocioAndClase(socio, clase)) {
            redirect.addFlashAttribute("error", "El socio ya está inscrito en esta clase.");
            return "redirect:/clases";
        }

        if (clase.getCupoDisponible() <= 0) {
            redirect.addFlashAttribute("error", "No hay cupos disponibles en esta clase.");
            return "redirect:/clases";
        }

        InscripcionClase inscripcion = new InscripcionClase();
        inscripcion.setSocio(socio);
        inscripcion.setClase(clase);
        inscripcionRepo.save(inscripcion);

        clase.setCupoDisponible(clase.getCupoDisponible() - 1);
        claseRepo.save(clase);

        redirect.addFlashAttribute("mensaje",
                socio.getNombre() + " inscrito en " + clase.getNombre() + " exitosamente.");
        return "redirect:/clases";
    }
}