package com.simdev.jdbctemplate.dao;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.context.annotation.Import;

/** @JdbcTest : base embarquée et JdbcTemplate, sans le reste de l'application. */
@JdbcTest
@Import(ProduitDao.class)
class ProduitDaoTest {

    @Autowired
    private ProduitDao dao;

    @Test
    void insererRenvoieLIdGenere() {
        Produit cree = dao.inserer("Clavier", new BigDecimal("49.90"));

        assertThat(cree.id()).isNotNull();
        assertThat(dao.trouver(cree.id())).contains(cree);
    }

    @Test
    void trouverInexistantRenvoieVide() {
        assertThat(dao.trouver(999L)).isEmpty();
    }

    @Test
    void listerTrieParPrix() {
        dao.inserer("Écran", new BigDecimal("199.00"));
        dao.inserer("Stylo", new BigDecimal("1.50"));

        assertThat(dao.lister()).extracting(Produit::nom).containsExactly("Stylo", "Écran");
    }

    @Test
    void supprimerRetourneSiLaLigneExistait() {
        Produit cree = dao.inserer("Souris", new BigDecimal("19.90"));

        assertThat(dao.supprimer(cree.id())).isTrue();
        assertThat(dao.supprimer(cree.id())).isFalse();
    }
}
