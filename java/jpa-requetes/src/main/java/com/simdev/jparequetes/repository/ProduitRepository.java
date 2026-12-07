package com.simdev.jparequetes.repository;

import com.simdev.jparequetes.model.Produit;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Trois façons d'écrire une requête, du plus simple au plus contrôlé :
 * 1. méthode dérivée : Spring lit le nom de la méthode ;
 * 2. JPQL avec @Query : la requête porte sur les entités, pas sur les tables ;
 * 3. pagination : Pageable porte la taille, la page et le tri.
 */
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    /** Méthode dérivée : SELECT ... WHERE categorie = ? ORDER BY prix ASC. */
    List<Produit> findByCategorieOrderByPrixAsc(String categorie);

    /** JPQL : les paramètres nommés évitent les erreurs de position. */
    @Query("select p from Produit p where p.prix between :min and :max order by p.prix")
    List<Produit> trouverDansFourchette(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    /** Pagination : Spring ajoute LIMIT/OFFSET et un COUNT pour le total. */
    Page<Produit> findByNomContainingIgnoreCase(String motif, Pageable pageable);
}
