package com.example.gestionetudiants.controller;

import com.example.gestionetudiants.model.Filiere;
import com.example.gestionetudiants.service.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService service;

    public FiliereController(FiliereService service) {
        this.service = service;
    }

    @GetMapping
    public String liste(Model model) {

        model.addAttribute("filieres", service.getAll());

        return "filieres/liste";
    }

    @GetMapping("/ajouter")
    public String ajouter(Model model) {

        model.addAttribute("filiere", new Filiere());

        return "filieres/ajouter";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Filiere filiere) {

        service.save(filiere);

        return "redirect:/filieres";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Integer id, Model model) {

        model.addAttribute("filiere", service.getById(id));

        return "filieres/modifier";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Filiere filiere) {

        service.update(filiere);

        return "redirect:/filieres";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {

        service.delete(id);

        return "redirect:/filieres";
    }

}