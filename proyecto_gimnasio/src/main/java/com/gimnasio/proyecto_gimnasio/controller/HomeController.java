package com.gimnasio.proyecto_gimnasio.controller;

import com.gimnasio.proyecto_gimnasio.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired private SocioRepository socioRepo;
    @Autowired private MaquinaRepository maquinaRepo;
    @Autowired private ClaseGrupalRepository claseRepo;
    @Autowired private RutinaRepository rutinaRepo;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("totalSocios",    socioRepo.count());
        model.addAttribute("totalMaquinas",  maquinaRepo.count());
        model.addAttribute("maquinasOk",     maquinaRepo.findByEstado("Disponible").size());
        model.addAttribute("totalClases",    claseRepo.count());
        model.addAttribute("totalRutinas",   rutinaRepo.count());
        return "index";
    }
}