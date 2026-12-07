# jpa-requetes — trois façons d'interroger avec Spring Data JPA

Même entité `Produit`, trois manières d'écrire une requête, du plus simple au plus contrôlé.

## Lancer

```bash
./gradlew test      # 3 tests
```

## Les trois formes

| Forme | Exemple du cours | Quand l'utiliser |
|---|---|---|
| Méthode dérivée | `findByCategorieOrderByPrixAsc` | Filtre simple, le nom de la méthode suffit |
| JPQL avec `@Query` | `trouverDansFourchette` | Requête plus riche, que le nom ne dit pas bien |
| Pagination | `findByNomContainingIgnoreCase(motif, Pageable)` | Listes longues : renvoyer une page, pas tout |

## Concepts clés

- **JPQL** : la requête porte sur les **entités** (`Produit`), pas sur les tables (`produit`). Les paramètres nommés (`:min`, `@Param`) évitent les erreurs de position.
- **Bornes incluses** : `between` inclut les deux valeurs. Le test vérifie `19.90` et `49.90`.
- **`Pageable`** : Spring ajoute `LIMIT` et `OFFSET`, et lance un `COUNT` séparé pour connaître le total. C'est pour ça que `getTotalElements()` renvoie le total, pas la taille de la page.
- **Tri** : `Sort.by("prix")` dans le `PageRequest`, à ne pas confondre avec un `ORDER BY` écrit dans la requête.

## Ce que tu dois savoir expliquer

1. Quelle différence entre une méthode dérivée et une requête JPQL ?
2. Pourquoi `getTotalElements()` ne dépend pas de la page demandée ?
3. Que se passe-t-il si tu écris `where p.prix between :min` sans `:max` ?
4. Pourquoi le test de pagination utilise-t-il `"r"` plutôt que `"e"` ?
