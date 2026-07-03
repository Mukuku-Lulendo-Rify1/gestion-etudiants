package com.example.gestionetudiants.repository;

import com.example.gestionetudiants.model.Filiere;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FiliereRepository {

    private final JdbcTemplate jdbcTemplate;

    public FiliereRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Filiere> findAll() {

        return jdbcTemplate.query(
                "SELECT * FROM filieres",
                new BeanPropertyRowMapper<>(Filiere.class)
        );
    }

    public Filiere findById(Integer id) {

        return jdbcTemplate.queryForObject(
                "SELECT * FROM filieres WHERE id=?",
                new BeanPropertyRowMapper<>(Filiere.class),
                id
        );
    }

    public void save(Filiere filiere) {

        jdbcTemplate.update(
                "INSERT INTO filieres(nom) VALUES(?)",
                filiere.getNom()
        );
    }

    public void update(Filiere filiere) {

        jdbcTemplate.update(
                "UPDATE filieres SET nom=? WHERE id=?",
                filiere.getNom(),
                filiere.getId()
        );
    }

    public void delete(Integer id) {

        jdbcTemplate.update(
                "DELETE FROM filieres WHERE id=?",
                id
        );
    }

}