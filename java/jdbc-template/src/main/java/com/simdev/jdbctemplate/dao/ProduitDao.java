package com.simdev.jdbctemplate.dao;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

/**
 * Accès aux données en SQL explicite avec JdbcTemplate.
 * Les paramètres passent par "?" : jamais de concaténation de valeurs dans la chaîne SQL.
 */
@Repository
public class ProduitDao {

    private static final RowMapper<Produit> LIGNE = (rs, n) ->
            new Produit(rs.getLong("id"), rs.getString("nom"), rs.getBigDecimal("prix"));

    private final JdbcTemplate jdbc;

    public ProduitDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Produit inserer(String nom, BigDecimal prix) {
        KeyHolder cle = new GeneratedKeyHolder();
        jdbc.update(connexion -> {
            var ps = connexion.prepareStatement(
                    "INSERT INTO produit (nom, prix) VALUES (?, ?)", new String[]{"id"});
            ps.setString(1, nom);
            ps.setBigDecimal(2, prix);
            return ps;
        }, cle);
        return new Produit(cle.getKey().longValue(), nom, prix);
    }

    public Optional<Produit> trouver(Long id) {
        try {
            return Optional.ofNullable(jdbc.queryForObject(
                    "SELECT id, nom, prix FROM produit WHERE id = ?", LIGNE, id));
        } catch (EmptyResultDataAccessException absent) {
            return Optional.empty();
        }
    }

    public List<Produit> lister() {
        return jdbc.query("SELECT id, nom, prix FROM produit ORDER BY prix", LIGNE);
    }

    public boolean supprimer(Long id) {
        return jdbc.update("DELETE FROM produit WHERE id = ?", id) > 0;
    }
}
