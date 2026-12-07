package com.simdev.mybatis.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import com.simdev.mybatis.model.Produit;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Transactional : chaque test est annulé à la fin, comme avec @DataJpaTest.
 */
@SpringBootTest
@Transactional
class ProduitMapperTest {

    @Autowired
    private ProduitMapper mapper;

    @Test
    void insererRemplitLIdGenere() {
        Produit produit = new Produit("Clavier", new BigDecimal("49.90"));

        mapper.inserer(produit);

        assertThat(produit.getId()).isNotNull();
        assertThat(mapper.trouver(produit.getId()).getNom()).isEqualTo("Clavier");
    }

    @Test
    void listerTrieParPrix() {
        mapper.inserer(new Produit("Écran", new BigDecimal("199.00")));
        mapper.inserer(new Produit("Stylo", new BigDecimal("1.50")));

        assertThat(mapper.lister()).extracting(Produit::getNom).containsExactly("Stylo", "Écran");
    }

    @Test
    void supprimerRetourneLeNombreDeLignes() {
        Produit produit = new Produit("Souris", new BigDecimal("19.90"));
        mapper.inserer(produit);

        assertThat(mapper.supprimer(produit.getId())).isEqualTo(1);
        assertThat(mapper.trouver(produit.getId())).isNull();
    }
}
