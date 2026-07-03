package com.example.gestionetudiants.controller.api;

import com.example.gestionetudiants.model.Inscription;
import com.example.gestionetudiants.service.InscriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionRestController {

    private final InscriptionService service;

    public InscriptionRestController(InscriptionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Inscription> getAll() {
        return service.getAll();
    }

    @PostMapping
    public void save(@RequestBody Inscription inscription) {

        service.save(inscription);

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {

        service.delete(id);

    }

}