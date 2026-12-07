package com.simdev.jpabasique.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.simdev.jpabasique.model.Produit;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

/**
 * @DataJpaTest ne charge que la couche JPA : base H2 en mémoire, transactions
 * annulées après chaque test. Chaque test montre une opération du repository.
 */
@DataJpaTest
class ProduitRepositoryTest {

    @Autowired
    private ProduitRepository produits;

    @Test
    void enregistrerAttribueUnId() {
        Produit saved = produits.save(new Produit("Clavier", new BigDecimal("49.90")));

        assertThat(saved.getId()).isNotNull();
    }

    @Test
    void trouverRetourneLEntiteEnregistree() {
        Produit saved = produits.save(new Produit("Souris", new BigDecimal("19.90")));

        assertThat(produits.findById(saved.getId()))
                .isPresent()
                .get()
                .extracting(Produit::getNom)
                .isEqualTo("Souris");
    }

    @Test
    void supprimerRetireLEntite() {
        Produit saved = produits.save(new Produit("Écran", new BigDecimal("199.00")));

        produits.deleteById(saved.getId());

        assertThat(produits.findById(saved.getId())).isEmpty();
    }
}
