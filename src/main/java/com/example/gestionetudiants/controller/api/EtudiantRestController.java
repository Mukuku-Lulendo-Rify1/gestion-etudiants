package com.example.gestionetudiants.controller.api;

import com.example.gestionetudiants.model.Etudiant;
import com.example.gestionetudiants.service.EtudiantService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantRestController {

    private final EtudiantService service;

    public EtudiantRestController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping
    public List<Etudiant> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public void save(@RequestBody Etudiant etudiant) {
        service.save(etudiant);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id,
                       @RequestBody Etudiant etudiant) {

        etudiant.setId(id);

        service.update(etudiant);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {

        service.delete(id);
    }

}