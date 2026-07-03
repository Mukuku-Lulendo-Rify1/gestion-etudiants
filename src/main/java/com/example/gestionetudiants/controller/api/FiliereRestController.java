package com.example.gestionetudiants.controller.api;

import com.example.gestionetudiants.model.Filiere;
import com.example.gestionetudiants.service.FiliereService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filieres")
public class FiliereRestController {

    private final FiliereService service;

    public FiliereRestController(FiliereService service) {
        this.service = service;
    }

    @GetMapping
    public List<Filiere> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Filiere getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public void save(@RequestBody Filiere filiere) {
        service.save(filiere);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id,
                       @RequestBody Filiere filiere) {

        filiere.setId(id);

        service.update(filiere);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {

        service.delete(id);
    }

}