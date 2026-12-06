# Cours : les transactions avec Spring

## 1. Pourquoi une transaction

Une méthode de service fait souvent plusieurs écritures : créer un auteur, puis un livre, puis mettre à jour un compteur. Si la deuxième écriture échoue, il faut annuler la première, sinon la base reste dans un état incohérent. Une **transaction** regroupe ces écritures : elles réussissent toutes, ou aucune ne reste.

Dans `jpa-relations`, `BookService.createBook` charge un auteur, ajoute un livre à sa liste, puis enregistre le livre. Ces trois opérations doivent être atomiques.

## 2. `@Transactional` ouvre et ferme la transaction

```java
@Transactional
public BookResponse createBook(String title, Long authorId) {
    Author author = authorRepository.findById(authorId).orElseThrow(...);
    Book book = new Book(title);
    author.addBook(book);
    bookRepository.save(book);
    return BookResponse.from(book);
}
```

Spring entoure la méthode d'une transaction : elle commence à l'entrée, et se termine à la sortie.

- Sortie normale : **commit**.
- Exception non vérifiée (`RuntimeException` ou `Error`) : **rollback**.
- Exception vérifiée (`Exception`, `IOException`…) : **commit**, par défaut.

Le rollback sur exception vérifiée est un piège. Pour annuler aussi dans ce cas : `@Transactional(rollbackFor = Exception.class)`.

## 3. Le proxy : pourquoi l'appel interne ne marche pas

Spring n'ouvre la transaction que lorsque l'appel passe par le **proxy** du bean, c'est-à-dire depuis un autre bean. Un appel interne ne passe pas par lui :

```java
@Service
public class BookService {

    public void importBooks(List<String> titles) {
        for (String title : titles) {
            createBook(title, 1L); // appel interne : pas de transaction propre
        }
    }

    @Transactional
    public BookResponse createBook(String title, Long authorId) { ... }
}
```

Dans `importBooks`, si la troisième création échoue, les deux premières restent. Même problème que `@Cacheable` : c'est le même mécanisme de proxy. Solutions : déplacer la méthode dans un autre bean, ou annoter `importBooks` avec `@Transactional` pour que toute la boucle soit une seule transaction.

## 4. `readOnly = true`

`@Transactional(readOnly = true)` sert aux lectures, comme `listBooks` dans `BookService`. Spring et Hibernate ne suivent pas les modifications des entités et n'envoient pas de flush : c'est une indication d'optimisation, pas une garantie de la base. Une méthode en lecture seule qui écrit peut donc perdre silencieusement son écriture.

## 5. Les transactions et le chargement paresseux

Une entité `LAZY` ne peut être chargée que pendant la transaction. Hors transaction, accéder à une collection lève une `LazyInitializationException`. C'est pour cela que les DTO (`BookResponse.from(book)`) sont construits **dans** la méthode transactionnelle : ils lisent les données avant la fermeture.

## 6. Ce que tu dois savoir expliquer

- Pourquoi `createAuthor` lève `IllegalArgumentException` avant tout `save` : rien n'a été écrit, donc rien à annuler.
- Pourquoi un `@Transactional` sur une méthode `private` n'a aucun effet.
- Pourquoi un appel interne ne déclenche pas de transaction, et deux façons de corriger.
- Quelle exception provoque un rollback par défaut, et laquelle ne provoque pas de rollback.

## 7. Exercice

Dans `jpa-relations`, écris un test qui :

1. appelle une méthode de service qui enregistre un auteur, puis lève une `RuntimeException` ;
2. vérifie avec `authorRepository.count()` que l'auteur n'a **pas** été enregistré.

Ensuite, remplace `RuntimeException` par une exception vérifiée et observe que l'auteur reste enregistré. Explique pourquoi, puis ajoute `rollbackFor = Exception.class`.

## 8. Validation

Tu sais expliquer, sans documentation, pourquoi un appel interne n'ouvre pas de transaction, et quel est le comportement par défaut face à une exception vérifiée.
