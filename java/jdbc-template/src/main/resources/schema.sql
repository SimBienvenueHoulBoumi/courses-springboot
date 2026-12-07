-- Schéma écrit à la main : pas d'entité, pas de génération par Hibernate.
-- Spring Boot exécute ce fichier au démarrage sur une base embarquée (H2).
CREATE TABLE IF NOT EXISTS produit (
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom  VARCHAR(100) NOT NULL,
    prix DECIMAL(10, 2) NOT NULL
);
