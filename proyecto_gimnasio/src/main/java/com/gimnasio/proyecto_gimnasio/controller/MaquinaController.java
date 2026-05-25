package com.gimnasio.proyecto_gimnasio.controller;

import com.gimnasio.proyecto_gimnasio.model.Maquina;
import com.gimnasio.proyecto_gimnasio.repository.MaquinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/maquinas") // <-- Define el prefijo "/maquinas" para todo este controlador
public class MaquinaController {

    @Autowired
    private MaquinaRepository maquinaRepo;

    // ── Listar máquinas (URL: GET /maquinas) ─────────────────────────────────
    @GetMapping
    public String listar(@RequestParam(required = false) String filtro, Model model) {
        List<Maquina> maquinas;
        if (filtro != null && !filtro.isBlank() && !filtro.equals("Todas")) {
            maquinas = maquinaRepo.findByEstado(filtro);
        } else {
            maquinas = maquinaRepo.findAll();
        }
        model.addAttribute("maquinas", maquinas);
        model.addAttribute("filtro", filtro);
        return "maquinas/lista";
    }

    // ── Formulario: nueva máquina (URL: GET /maquinas/nueva) ─────────────────
    @GetMapping("/nueva") // <-- Corregido: quitamos "maquinas/"
    public String formularioNueva(Model model) {
        model.addAttribute("maquina", new Maquina());
        model.addAttribute("accion", "Registrar");
        return "maquinas/formulario";
    }

    // ── Guardar nueva máquina (URL: POST /maquinas/guardar) ──────────────────
    @PostMapping("/guardar") // <-- Corregido: quitamos "maquinas/"
    public String guardar(@ModelAttribute Maquina maquina, RedirectAttributes redirect) {
        if (maquina.getEstado() == null || maquina.getEstado().isBlank()) {
            maquina.setEstado("Disponible");
        }
        maquinaRepo.save(maquina);
        redirect.addFlashAttribute("mensaje", "Máquina guardada correctamente.");
        return "redirect:/maquinas";
    }

    // ── Formulario: editar máquina (URL: GET /maquinas/editar/{id}) ──────────
    @GetMapping("/editar/{id}") // <-- Corregido: quitamos "maquinas/"
    public String formularioEditar(@PathVariable Integer id, Model model) {
        Maquina maquina = maquinaRepo.findById(id).orElse(null);
        if (maquina == null) return "redirect:/maquinas";
        model.addAttribute("maquina", maquina);
        model.addAttribute("accion", "Actualizar");
        return "maquinas/formulario";
    }

    // ── Actualizar máquina (URL: POST /maquinas/actualizar) ──────────────────
    @PostMapping("/actualizar") // <-- Corregido: quitamos "maquinas/"
    public String actualizar(@ModelAttribute Maquina maquina, RedirectAttributes redirect) {
        maquinaRepo.save(maquina);
        redirect.addFlashAttribute("mensaje", "Máquina actualizada correctamente.");
        return "redirect:/maquinas";
    }

    // ── Cambiar estado rápido (URL: GET /maquinas/cambiarEstado/{id}) ────────
    @GetMapping("/cambiarEstado/{id}") // <-- Corregido: quitamos "maquinas/"
    public String cambiarEstado(@PathVariable Integer id, RedirectAttributes redirect) {
        Maquina maquina = maquinaRepo.findById(id).orElse(null);
        if (maquina != null) {
            String nuevo = "Disponible".equals(maquina.getEstado()) ? "En mantenimiento" : "Disponible";
            maquina.setEstado(nuevo);
            maquinaRepo.save(maquina);
            redirect.addFlashAttribute("mensaje", "Estado cambiado a: " + nuevo);
        }
        return "redirect:/maquinas";
    }

    // ── Eliminar máquina (URL: GET /maquinas/eliminar/{id}) ──────────────────
    @GetMapping("/eliminar/{id}") // <-- Corregido: quitamos "maquinas/"
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
        maquinaRepo.deleteById(id);
        redirect.addFlashAttribute("mensaje", "Máquina eliminada.");
        return "redirect:/maquinas";
    }
}