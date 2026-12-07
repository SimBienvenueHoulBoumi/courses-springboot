# jpa-basique — premiers pas avec JPA

CRUD complet sur une entité `Produit` : Spring Data JPA génère le repository, Hibernate génère le SQL, H2 stocke les données en mémoire.

## Lancer

```bash
./gradlew bootRun   # http://localhost:8080/produits
./gradlew test      # 4 tests
```

## Concepts clés

- **`@Entity` et `@Id`** : la classe devient une table, le champ `id` la clé primaire. `GenerationType.IDENTITY` demande à la base de numéroter les lignes.
- **Constructeur sans argument** : JPA en a besoin pour créer les objets qu'il relit en base.
- **`JpaRepository`** : une interface suffit. `save`, `findById`, `findAll`, `deleteById` existent sans une ligne d'implémentation.
- **Transactions** : `@Transactional` sur le service. Une écriture qui échoue annule tout ce qui précède dans la même méthode.
- **`readOnly = true`** : pour les lectures, Hibernate ne suit pas les modifications de l'entité, ce qui allège la session.
- **DTO en `record`** : le contrôleur n'expose pas l'entité. Une entité qui sort de l'API peut dévoiler des champs internes et figer le schéma.
- **`open-in-view: false`** : la session JPA se ferme avec la transaction. Un accès paresseux hors transaction échoue au lieu de cacher un problème.

## Ce que tu dois savoir expliquer

1. Pourquoi JPA veut un constructeur sans argument ?
2. Qu'est-ce que `save` fait quand l'entité a déjà un `id` ?
3. Pourquoi renvoyer un `ProduitResponse` plutôt que l'entité ?
4. Qu'est-ce que `@DataJpaTest` charge, et qu'est-ce qu'il ne charge pas ?
