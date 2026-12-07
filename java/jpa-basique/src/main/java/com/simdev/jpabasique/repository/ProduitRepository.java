package com.simdev.jpabasique.repository;

import com.simdev.jpabasique.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data : l'interface suffit. Spring génère l'implémentation
 * avec save, findById, findAll, deleteById et count.
 */
public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
