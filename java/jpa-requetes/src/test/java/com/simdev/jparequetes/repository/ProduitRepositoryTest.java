package com.simdev.jparequetes.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.simdev.jparequetes.model.Produit;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@DataJpaTest
class ProduitRepositoryTest {

    @Autowired
    private ProduitRepository produits;

    @BeforeEach
    void jeuDeDonnees() {
        produits.save(new Produit("Clavier", "informatique", new BigDecimal("49.90")));
        produits.save(new Produit("Souris", "informatique", new BigDecimal("19.90")));
        produits.save(new Produit("Écran", "informatique", new BigDecimal("199.00")));
        produits.save(new Produit("Stylo", "papeterie", new BigDecimal("1.50")));
    }

    @Test
    void methodeDeriveeTrieParPrix() {
        List<Produit> resultat = produits.findByCategorieOrderByPrixAsc("informatique");

        assertThat(resultat).extracting(Produit::getNom)
                .containsExactly("Souris", "Clavier", "Écran");
    }

    @Test
    void jpqlFiltreLesBornesIncluses() {
        List<Produit> resultat = produits.trouverDansFourchette(new BigDecimal("19.90"), new BigDecimal("49.90"));

        assertThat(resultat).extracting(Produit::getNom)
                .containsExactly("Souris", "Clavier");
    }

    @Test
    void paginationRenvoieLaPageEtLeTotal() {
        // "r" est dans Clavier, Souris et Écran : 3 résultats, pages de 2
        Page<Produit> page = produits.findByNomContainingIgnoreCase(
                "r", PageRequest.of(0, 2, Sort.by("prix")));

        assertThat(page.getTotalElements()).isEqualTo(3);
        assertThat(page.getTotalPages()).isEqualTo(2);
        assertThat(page.getContent()).extracting(Produit::getNom)
                .containsExactly("Souris", "Clavier");
    }
}
