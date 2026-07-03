package com.example.gestionetudiants.repository;

import com.example.gestionetudiants.model.Etudiant;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EtudiantRepository {

    private final JdbcTemplate jdbcTemplate;

    public EtudiantRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Liste des étudiants
    public List<Etudiant> findAll() {
        String sql = "SELECT * FROM etudiants";
        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Etudiant.class));
    }

    // Recherche par id
    public Etudiant findById(Integer id) {
        String sql = "SELECT * FROM etudiants WHERE id=?";
        return jdbcTemplate.queryForObject(sql,
                new BeanPropertyRowMapper<>(Etudiant.class),
                id);
    }

    // Ajouter
    public void save(Etudiant etudiant) {

        String sql = """
                INSERT INTO etudiants(nom,prenom,email)
                VALUES(?,?,?)
                """;

        jdbcTemplate.update(sql,
                etudiant.getNom(),
                etudiant.getPrenom(),
                etudiant.getEmail());
    }

    // Modifier
    public void update(Etudiant etudiant) {

        String sql = """
                UPDATE etudiants
                SET nom=?,prenom=?,email=?
                WHERE id=?
                """;

        jdbcTemplate.update(sql,
                etudiant.getNom(),
                etudiant.getPrenom(),
                etudiant.getEmail(),
                etudiant.getId());
    }

    // Supprimer
    public void delete(Integer id) {

        jdbcTemplate.update(
                "DELETE FROM etudiants WHERE id=?",
                id);
    }

}
