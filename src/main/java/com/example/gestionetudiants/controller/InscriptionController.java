package com.example.gestionetudiants.controller;

import com.example.gestionetudiants.model.Inscription;
import com.example.gestionetudiants.service.EtudiantService;
import com.example.gestionetudiants.service.FiliereService;
import com.example.gestionetudiants.service.InscriptionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inscriptions")
public class InscriptionController {

    private final InscriptionService inscriptionService;
    private final EtudiantService etudiantService;
    private final FiliereService filiereService;

    public InscriptionController(
            InscriptionService inscriptionService,
            EtudiantService etudiantService,
            FiliereService filiereService) {

        this.inscriptionService = inscriptionService;
        this.etudiantService = etudiantService;
        this.filiereService = filiereService;
    }

    @GetMapping
    public String liste(Model model) {

        model.addAttribute("inscriptions", inscriptionService.getAll());

        return "inscriptions/liste";
    }

    @GetMapping("/ajouter")
    public String ajouter(Model model) {

        model.addAttribute("inscription", new Inscription());

        // Liste des étudiants
        model.addAttribute("etudiants", etudiantService.getAll());

        // Liste des filières
        model.addAttribute("filieres", filiereService.getAll());

        return "inscriptions/ajouter";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Inscription inscription) {

        inscriptionService.save(inscription);

        return "redirect:/inscriptions";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {

        inscriptionService.delete(id);

        return "redirect:/inscriptions";
    }

}