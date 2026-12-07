package com.simdev.jpabasique.service;

import com.simdev.jpabasique.model.Produit;
import com.simdev.jpabasique.repository.ProduitRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProduitService {

    private final ProduitRepository produits;

    public ProduitService(ProduitRepository produits) {
        this.produits = produits;
    }

    @Transactional
    public Produit creer(String nom, BigDecimal prix) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (prix == null || prix.signum() < 0) {
            throw new IllegalArgumentException("Le prix doit être positif ou nul");
        }
        return produits.save(new Produit(nom, prix));
    }

    /** Lecture seule : Hibernate ne vérifie pas les modifications de cette transaction. */
    @Transactional(readOnly = true)
    public List<Produit> lister() {
        return produits.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Produit> trouver(Long id) {
        return produits.findById(id);
    }

    @Transactional
    public boolean supprimer(Long id) {
        if (!produits.existsById(id)) {
            return false;
        }
        produits.deleteById(id);
        return true;
    }
}
