package com.example.gestionetudiants.service;

import com.example.gestionetudiants.model.Filiere;
import com.example.gestionetudiants.repository.FiliereRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereService {

    private final FiliereRepository repository;

    public FiliereService(FiliereRepository repository) {
        this.repository = repository;
    }

    public List<Filiere> getAll() {
        return repository.findAll();
    }

    public Filiere getById(Integer id) {
        return repository.findById(id);
    }

    public void save(Filiere filiere) {
        repository.save(filiere);
    }

    public void update(Filiere filiere) {
        repository.update(filiere);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }
}