package com.example.gestionetudiants.controller;

import com.example.gestionetudiants.model.Etudiant;
import com.example.gestionetudiants.service.EtudiantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping
    public String liste(Model model) {

        model.addAttribute("etudiants", service.getAll());

        return "etudiants/liste";
    }

    @GetMapping("/ajouter")
    public String ajouter(Model model) {

        model.addAttribute("etudiant", new Etudiant());

        return "etudiants/ajouter";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Etudiant etudiant) {

        service.save(etudiant);

        return "redirect:/etudiants";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Integer id, Model model) {

        model.addAttribute("etudiant", service.getById(id));

        return "etudiants/modifier";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Etudiant etudiant) {

        service.update(etudiant);

        return "redirect:/etudiants";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {

        service.delete(id);

        return "redirect:/etudiants";
    }

}