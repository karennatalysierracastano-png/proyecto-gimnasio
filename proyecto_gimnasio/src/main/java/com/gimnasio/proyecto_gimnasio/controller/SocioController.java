package com.gimnasio.proyecto_gimnasio.controller;

import com.gimnasio.proyecto_gimnasio.model.Membresia;
import com.gimnasio.proyecto_gimnasio.model.Socio;
import com.gimnasio.proyecto_gimnasio.repository.MembresiaRepository;
import com.gimnasio.proyecto_gimnasio.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/socios") // <-- Este ya define el prefijo "/socios" para todo el archivo
public class SocioController {

    @Autowired
    private SocioRepository socioRepo;

    @Autowired
    private MembresiaRepository membresiaRepo;

    // ── Listar todos los socios (URL: GET /socios) ───────────────────────────
    @GetMapping
    public String listar(@RequestParam(required = false) String buscar, Model model) {
        List<Socio> socios;
        if (buscar != null && !buscar.isBlank()) {
            socios = socioRepo.findByNombreContainingIgnoreCase(buscar);
        } else {
            socios = socioRepo.findAll();
        }
        model.addAttribute("socios", socios);
        model.addAttribute("buscar", buscar);
        return "socios/lista";
    }

    // ── Formulario: nuevo socio (URL: GET /socios/nuevo) ──────────────────────
    @GetMapping("/nuevo") // <-- Corregido: quitamos "socios/"
    public String formularioNuevo(Model model) {
        model.addAttribute("socio", new Socio());
        model.addAttribute("membresia", new Membresia());
        model.addAttribute("accion", "Registrar");
        return "socios/formulario";
    }

    // ── Guardar nuevo socio (URL: POST /socios/guardar) ───────────────────────
    @PostMapping("/guardar") // <-- Corregido: quitamos "socios/"
    public String guardar(@ModelAttribute Socio socio,
                          @ModelAttribute Membresia membresia,
                          RedirectAttributes redirect) {
        Socio savedSocio = socioRepo.save(socio);

        membresia.setSocio(savedSocio);
        if (membresia.getEstado() == null || membresia.getEstado().isBlank()) {
            membresia.setEstado("Activa");
        }
        membresiaRepo.save(membresia);

        redirect.addFlashAttribute("mensaje", "Socio registrado correctamente.");
        return "redirect:/socios";
    }

    // ── Formulario: editar socio (URL: GET /socios/editar/{id}) ───────────────
    @GetMapping("/editar/{id}") // <-- Corregido: quitamos "socios/"
    public String formularioEditar(@PathVariable Integer id, Model model) {
        Optional<Socio> socioOpt = socioRepo.findById(id);
        if (socioOpt.isEmpty()) return "redirect:/socios";

        Socio socio = socioOpt.get();
        Membresia membresia = membresiaRepo.findBySocio(socio).orElse(new Membresia());

        model.addAttribute("socio", socio);
        model.addAttribute("membresia", membresia);
        model.addAttribute("accion", "Actualizar");
        return "socios/formulario";
    }

    // ── Actualizar socio (URL: POST /socios/actualizar) ────────────────────────
    @PostMapping("/actualizar") // <-- Corregido: quitamos "socios/"
    public String actualizar(@ModelAttribute Socio socio,
                             @ModelAttribute Membresia membresia,
                             RedirectAttributes redirect) {
        socioRepo.save(socio);

        if (membresia.getId() != null) {
            membresia.setSocio(socio);
            membresiaRepo.save(membresia);
        }

        redirect.addFlashAttribute("mensaje", "Socio actualizado correctamente.");
        return "redirect:/socios";
    }

    // ── Eliminar socio (URL: GET /socios/eliminar/{id}) ────────────────────────
    @GetMapping("/eliminar/{id}") // <-- Corregido: quitamos "socios/"
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
        Optional<Socio> socioOpt = socioRepo.findById(id);
        if (socioOpt.isPresent()) {
            Socio socio = socioOpt.get();
            membresiaRepo.findBySocio(socio).ifPresent(membresiaRepo::delete);
            socioRepo.deleteById(id);
            redirect.addFlashAttribute("mensaje", "Socio eliminado.");
        }
        return "redirect:/socios";
    }
}