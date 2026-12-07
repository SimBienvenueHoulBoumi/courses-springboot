package com.simdev.jparequetes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String categorie;

    private BigDecimal prix;

    protected Produit() {
        // requis par JPA
    }

    public Produit(String nom, String categorie, BigDecimal prix) {
        this.nom = nom;
        this.categorie = categorie;
        this.prix = prix;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getCategorie() {
        return categorie;
    }

    public BigDecimal getPrix() {
        return prix;
    }
}
