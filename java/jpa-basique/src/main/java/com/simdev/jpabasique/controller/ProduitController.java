package com.simdev.jpabasique.controller;

import com.simdev.jpabasique.model.Produit;
import com.simdev.jpabasique.service.ProduitService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produits")
public class ProduitController {

    /** Requête entrante : un record évite d'exposer l'entité JPA directement. */
    public record ProduitRequest(String nom, BigDecimal prix) {
    }

    /** Réponse sortante : seuls les champs voulus quittent l'API. */
    public record ProduitResponse(Long id, String nom, BigDecimal prix) {
        static ProduitResponse depuis(Produit produit) {
            return new ProduitResponse(produit.getId(), produit.getNom(), produit.getPrix());
        }
    }

    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProduitResponse> lister() {
        return service.lister().stream().map(ProduitResponse::depuis).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProduitResponse> trouver(@PathVariable Long id) {
        return service.trouver(id)
                .map(p -> ResponseEntity.ok(ProduitResponse.depuis(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProduitResponse> creer(@RequestBody ProduitRequest requete) {
        Produit cree = service.creer(requete.nom(), requete.prix());
        return ResponseEntity.status(HttpStatus.CREATED).body(ProduitResponse.depuis(cree));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        return service.supprimer(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
