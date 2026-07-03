package com.example.gestionetudiants.repository;

import com.example.gestionetudiants.model.Inscription;
import org.simpleflatmapper.jdbc.spring.JdbcTemplateMapperFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InscriptionRepository {

    private final JdbcTemplate jdbcTemplate;

    public InscriptionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Inscription> findAll() {

        String sql = """
                SELECT

                i.id,

                i.date_inscription AS dateInscription,

                i.etudiant_id AS etudiantId,

                i.filiere_id AS filiereId,

                e.nom AS nomEtudiant,

                e.prenom AS prenomEtudiant,

                e.email,

                f.nom AS nomFiliere

                FROM inscriptions i

                INNER JOIN etudiants e
                ON i.etudiant_id=e.id

                INNER JOIN filieres f
                ON i.filiere_id=f.id
                """;

        return jdbcTemplate.query(
                sql,
                JdbcTemplateMapperFactory
                        .newInstance()
                        .newRowMapper(Inscription.class)
        );
    }

    public void save(Inscription inscription) {

        String sql = """
                INSERT INTO inscriptions
                (date_inscription,etudiant_id,filiere_id)

                VALUES(?,?,?)
                """;

        jdbcTemplate.update(
                sql,

                inscription.getDateInscription(),

                inscription.getEtudiantId(),

                inscription.getFiliereId()
        );
    }

    public void delete(Integer id) {

        jdbcTemplate.update(
                "DELETE FROM inscriptions WHERE id=?",
                id
        );
    }

}