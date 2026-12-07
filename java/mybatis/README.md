# mybatis — mapping SQL avec des annotations

Un mapper est une interface : MyBatis génère l'implémentation à partir du SQL écrit dans les annotations. Le SQL reste visible et maîtrisé, comme avec JdbcTemplate, sans écrire le code de conversion.

## Lancer

```bash
./gradlew test      # 3 tests
```

## Concepts clés

- **`@Mapper`** : déclare l'interface au conteneur Spring.
- **`#{nom}`** : paramètre lié à une propriété de l'objet, jamais concaténé dans le SQL.
- **`@Options(useGeneratedKeys = true, keyProperty = "id")`** : remplit l'`id` de l'objet passé à `inserer` après l'insertion.
- **Objet de données** : `Produit` a des setters et un constructeur vide, car MyBatis remplit les propriétés une par une. Aucune annotation JPA.
- **`@Transactional` dans le test** : chaque test est annulé à la fin, comme `@DataJpaTest`.

## Ce que tu dois savoir expliquer

1. Qui écrit le SQL dans MyBatis, qui le génère dans JPA ?
2. À quoi sert `#{...}` et pourquoi ne jamais le remplacer par une concaténation ?
3. Comment l'`id` revient-il dans l'objet après `inserer` ?
4. Quand préférer MyBatis à JPA ?
