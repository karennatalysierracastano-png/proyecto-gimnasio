package com.gimnasio.proyecto_gimnasio.controller;

import com.gimnasio.proyecto_gimnasio.model.Rutina;
import com.gimnasio.proyecto_gimnasio.model.Socio;
import com.gimnasio.proyecto_gimnasio.repository.MaquinaRepository;
import com.gimnasio.proyecto_gimnasio.repository.RutinaRepository;
import com.gimnasio.proyecto_gimnasio.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/rutinas")
public class RutinaController {

    @Autowired
    private RutinaRepository rutinaRepo;

    @Autowired
    private SocioRepository socioRepo;

    @Autowired
    private MaquinaRepository maquinaRepo;

    // URL: GET /rutinas
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("rutinas", rutinaRepo.findAll());
        model.addAttribute("socios", socioRepo.findAll());
        return "rutinas/lista";
    }

    // URL: GET /rutinas/nueva
    @GetMapping("/nueva")
    public String formularioNueva(Model model) {
        model.addAttribute("rutina", new Rutina());
        model.addAttribute("maquinas", maquinaRepo.findAll());
        model.addAttribute("accion", "Registrar");
        return "rutinas/formulario";
    }

    // URL: POST /rutinas/guardar
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Rutina rutina, RedirectAttributes redirect) {
        rutinaRepo.save(rutina);
        redirect.addFlashAttribute("mensaje", "Rutina guardada correctamente.");
        return "redirect:/rutinas";
    }

    // URL: GET /rutinas/editar/{id}
    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Integer id, Model model) {
        Rutina rutina = rutinaRepo.findById(id).orElse(null);
        if (rutina == null) return "redirect:/rutinas";
        model.addAttribute("rutina", rutina);
        model.addAttribute("maquinas", maquinaRepo.findAll());
        model.addAttribute("accion", "Actualizar");
        return "rutinas/formulario";
    }

    // URL: POST /rutinas/actualizar
    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Rutina rutina, RedirectAttributes redirect) {
        rutinaRepo.save(rutina);
        redirect.addFlashAttribute("mensaje", "Rutina actualizada.");
        return "redirect:/rutinas";
    }

    // URL: GET /rutinas/eliminar/{id}
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
        rutinaRepo.deleteById(id);
        redirect.addFlashAttribute("mensaje", "Rutina eliminada.");
        return "redirect:/rutinas";
    }

    // URL: GET /rutinas/perfil/{socioId}
    @GetMapping("/perfil/{socioId}")
    public String rutinasPorPerfil(@PathVariable Integer socioId, Model model) {
        Optional<Socio> socioOpt = socioRepo.findById(socioId);
        if (socioOpt.isEmpty()) return "redirect:/rutinas";

        Socio socio = socioOpt.get();
        List<Rutina> rutinas = rutinaRepo.findByPerfil(
                socio.getGenero(),
                socio.getEdad() != null ? socio.getEdad() : 0,
                socio.getPesoKg() != null ? socio.getPesoKg() : 0.0
        );

        model.addAttribute("socio", socio);
        model.addAttribute("rutinas", rutinas);
        return "rutinas/perfil";
    }
}