package com.simdev.mybatis.model;

import java.math.BigDecimal;

/**
 * Objet de données simple : MyBatis remplit les propriétés par leurs setters.
 * Aucune annotation JPA : le SQL est écrit à la main dans le mapper.
 */
public class Produit {

    private Long id;
    private String nom;
    private BigDecimal prix;

    public Produit() {
        // requis par MyBatis pour créer l'objet avant de remplir ses champs
    }

    public Produit(String nom, BigDecimal prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }
}
