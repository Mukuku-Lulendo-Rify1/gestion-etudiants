package com.example.gestionetudiants.service;

import com.example.gestionetudiants.model.Etudiant;
import com.example.gestionetudiants.repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repository;

    public EtudiantService(EtudiantRepository repository) {
        this.repository = repository;
    }

    public List<Etudiant> getAll() {
        return repository.findAll();
    }

    public Etudiant getById(Integer id) {
        return repository.findById(id);
    }

    public void save(Etudiant etudiant) {
        repository.save(etudiant);
    }

    public void update(Etudiant etudiant) {
        repository.update(etudiant);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }
}