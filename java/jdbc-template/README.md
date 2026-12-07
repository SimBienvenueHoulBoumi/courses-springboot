# jdbc-template — SQL explicite avec JdbcTemplate

Pas d'ORM ici : le SQL est écrit à la main, `JdbcTemplate` s'occupe de la connexion, des exceptions et de la fermeture des ressources.

## Lancer

```bash
./gradlew test      # 4 tests
```

## Concepts clés

- **`schema.sql`** : le schéma est écrit à la main. Spring Boot l'exécute au démarrage sur une base embarquée. Aucune entité ne le génère.
- **`RowMapper`** : transforme chaque ligne du résultat en objet Java. Une seule place pour la correspondance colonnes/champs.
- **`?` et paramètres liés** : les valeurs ne sont jamais concaténées dans la chaîne SQL, pour éviter l'injection SQL.
- **`GeneratedKeyHolder`** : récupère l'id généré par la base après un `INSERT`.
- **`EmptyResultDataAccessException`** : `queryForObject` la lève quand aucune ligne ne correspond. Le DAO la traduit en `Optional.empty()`.
- **`@JdbcTest`** : charge seulement l'accès aux données, avec une base embarquée et des transactions annulées.

## Ce que tu dois savoir expliquer

1. Quelle différence avec JPA : qui écrit le SQL, qui convertit les lignes ?
2. Pourquoi `?` plutôt que `"WHERE nom = '" + nom + "'"` ?
3. À quoi sert `RowMapper` ?
4. Pourquoi `ProduitDao` est-il annoté `@Import` dans le test ?
