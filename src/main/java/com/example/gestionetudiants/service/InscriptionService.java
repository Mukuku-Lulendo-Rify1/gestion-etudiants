package com.example.gestionetudiants.service;

import com.example.gestionetudiants.model.Inscription;
import com.example.gestionetudiants.repository.InscriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InscriptionService {

    private final InscriptionRepository repository;

    public InscriptionService(InscriptionRepository repository) {
        this.repository = repository;
    }

    public List<Inscription> getAll() {
        return repository.findAll();
    }

    public void save(Inscription inscription) {
        repository.save(inscription);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }
}