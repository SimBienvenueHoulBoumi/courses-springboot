# courses — parcours Spring Boot en 4 semaines

## Objectif

À la fin du mois, tu dois être capable de **construire seul, de tête, une API REST Spring Boot complète** : entités, repository, service, contrôleur, gestion des erreurs, tests, et une architecture choisie parmi les quatre étudiées ici.

Concrètement, tu dois pouvoir, sans regarder le code :

- créer un projet Gradle Spring Boot qui compile et dont les tests passent ;
- écrire un CRUD REST complet avec validation et réponses d'erreur propres ;
- expliquer et appliquer la différence entre les architectures 3-tiers, hexagonale, clean et modulaire ;
- écrire des tests unitaires, des slices (`@DataJpaTest`, `@WebMvcTest`) et un test d'intégration ;
- diagnostiquer un projet qui ne compile pas ou dont les tests ne tournent pas.

## Cours transverses

- [Les transactions avec Spring](cours/transactions.md) : `@Transactional`, rollback, proxy, `readOnly`, chargement paresseux. À lire avant `jpa-relations` et `capstone-gestion-projets`.

## Les projets de ce dossier

| Projet | Ce qu'il enseigne | Statut |
|--------|-------------------|--------|
| `java/ntiers-taskmanagers` | Référence : Controller → Service → Repository (JPA) → base | complet, 27 tests |
| `java/hexagonal-taskmanagers` | Ports et adaptateurs, domaine sans Spring | **squelette** : `TaskService` à implémenter |
| `java/clean-taskmanagers` | Entités, cas d'usage, interfaces, frameworks | complet, 1 test |
| `java/modular-taskmanagers` | Monolithe découpé en packages (domain, application, infrastructure, presentation) | complet, 1 test |
| `java/tests-taskmanagers` | Les types de tests : unitaire, slice JPA, slice web, intégration | complet, 20 tests |
| `java/exceptions-taskmanagers` | Exceptions métier, `@RestControllerAdvice`, ProblemDetail, validation | complet, 14 tests |

Chaque projet a son README qui explique sa structure, ses endpoints et comment le lancer.

## Base de données locale avec un devconteneur

Les projets `jpa-basique`, `jpa-requetes`, `jdbc-template` et `mybatis` tournent sur H2 en mémoire, sans rien installer. Pour travailler sur un vrai PostgreSQL, comme en entreprise, lance la base dans un devconteneur : elle ne pollue pas ta machine, et tu la supprimes en une commande.

### 1. Prérequis

- Docker (Docker Desktop ou Colima), VS Code avec l'extension **Dev Containers**.

### 2. Créer la base avec un devconteneur

Dans le dossier du projet, crée deux fichiers.

`.devcontainer/docker-compose.yml` : la base PostgreSQL, sans mot de passe écrit en clair dans le dépôt.

```yaml
services:
  app:
    image: mcr.microsoft.com/devcontainers/java:1-21-bookworm
    volumes:
      - ..:/workspaces/projet:cached
    command: sleep infinity
    depends_on:
      - db

  db:
    image: postgres:17
    environment:
      POSTGRES_DB: cours
      POSTGRES_USER: dev
      POSTGRES_PASSWORD: ${DB_PASSWORD}
    ports:
      - "127.0.0.1:5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data

volumes:
  pgdata:
```

`.devcontainer/devcontainer.json` : le conteneur de développement, rattaché au service `app`.

```json
{
  "name": "cours-postgres",
  "dockerComposeFile": "docker-compose.yml",
  "service": "app",
  "workspaceFolder": "/workspaces/projet",
  "features": {
    "ghcr.io/devcontainers/features/java:1": { "version": "21" }
  },
  "remoteUser": "vscode"
}
```

Le mot de passe n'est jamais versionné. Crée un fichier `.devcontainer/.env`, ajouté à `.gitignore` :

```bash
DB_PASSWORD=change-moi-en-local
```

### 3. Lancer et utiliser

1. Dans VS Code : **Dev Containers: Reopen in Container**.
2. Le service `db` démarre ; la base est joignable sur `localhost:5432` depuis ta machine et depuis le conteneur `app` (nom d'hôte `db`).
3. Pour un test rapide depuis le terminal du conteneur :

```bash
psql "postgresql://dev:${DB_PASSWORD}@db:5432/cours" -c "select 1;"
```

### 4. Brancher le projet

Dans `src/main/resources/application.yml`, remplace l'URL H2 par PostgreSQL et lis le mot de passe dans une variable d'environnement :

```yaml
spring:
  datasource:
    url: jdbc:postgresql://db:5432/cours
    username: dev
    password: ${DB_PASSWORD}
  jpa:
    hibernate:
      ddl-auto: validate
```

Ajoute la dépendance du pilote PostgreSQL dans `build.gradle` :

```gradle
runtimeOnly 'org.postgresql:postgresql'
```

Avec `ddl-auto: validate`, Hibernate vérifie le schéma sans le modifier : c'est la règle en entreprise, où le schéma change par migrations. Pour créer les tables au premier lancement, utilise `create-drop` le temps du cours, puis passe à `validate`.

### 5. Réinitialiser ou supprimer

- Repartir de zéro : **Dev Containers: Rebuild Container**, puis supprime le volume `pgdata` (`docker volume rm <projet>_pgdata`).
- Tout supprimer : **Dev Containers: Remove Container**, puis `docker volume rm <projet>_pgdata`.

### Pièges fréquents

- **`password authentication failed`** : `DB_PASSWORD` n'est pas défini dans `.devcontainer/.env`, ou le volume `pgdata` a été créé avec un autre mot de passe. Supprime le volume pour repartir de zéro.
- **Port 5432 déjà utilisé** : un PostgreSQL local tourne déjà. Arrête-le, ou change le port publié (`"127.0.0.1:5433:5432"`) et l'URL.
- **`Connection refused` depuis l'application** : depuis le conteneur `app`, utilise `db`, pas `localhost`.

**Ordre conseillé** : `ntiers` → `tests` → `exceptions` → `clean` → `modular` → `hexagonal`.
Commence par la référence, apprends à la tester, puis à gérer les erreurs, puis compare les architectures du plus simple au plus découplé.

## Planning : 4 semaines

### Semaine 1 — Les fondations (ntiers)
- Lire `java/ntiers-taskmanagers` de haut en bas : application, entité, repository, service, contrôleur.
- Lancer les tests (`./gradlew test`) et lire chacun une fois.
- **Exercice** : recréer `ntiers` depuis une page blanche (entité, repository, service, contrôleur), sans copier. Pas de regard vers l'original avant d'avoir bloqué.
- **Validation** : tu peux écrire de mémoire un `@GetMapping` qui renvoie 404 si l'élément n'existe pas.

### Semaine 2 — Tester (tests-taskmanagers)
- Lire les quatre types de tests dans l'ordre : unitaire, `@DataJpaTest`, `@WebMvcTest`, `@SpringBootTest`.
- Pour chacun, répondre à voix haute : « Qu'est-ce qui démarre ? Qu'est-ce qui est mocké ? »
- **Exercice** : écrire de zéro un `TaskServiceTest` avec Mockito, puis un test paramétré sur les entrées vides.
- **Validation** : tu sais expliquer pourquoi un `@BeforeEach` qui stub des méthodes non appelées fait échouer un test Mockito.

### Semaine 3 — Erreurs (exceptions-taskmanagers)
- Lire `GlobalExceptionHandler` et les trois exceptions.
- **Exercice** : ajouter une exception `InvalidTaskException` (422) avec son handler et deux tests.
- **Validation** : tu sais écrire de mémoire un `@ExceptionHandler` qui renvoie un `ProblemDetail`, et expliquer pourquoi les erreurs 500 ne doivent pas exposer le message technique.

### Semaine 4 — Architectures (clean, modular, hexagonal)
- Pour chaque architecture, dessiner au brouillon le graphe des dépendances **avant** d'ouvrir le code, puis vérifier.
- Répondre aux questions : où vit l'entité ? Qui connaît l'interface ? Qui connaît l'implémentation ?
- **Exercice final** : terminer `java/hexagonal-taskmanagers` (implémenter `TaskService.createTask` et les autres cas d'usage) sans toucher aux tests existants, puis les faire passer.
- **Validation** : tu peux expliquer en deux minutes pourquoi le domaine de `hexagonal` ne contient aucune annotation Spring.

## Méthode pour apprendre « de tête »

1. **Lire puis fermer.** Lis un fichier, ferme-le, réécris-le de mémoire. Compare ensuite.
2. **Une page blanche par semaine.** Recrée un projet complet sans copier-coller. Chronomètre-toi : l'objectif est de passer de 3 heures à 45 minutes.
3. **Provoquer les erreurs.** Casse volontairement un test (retire un `@Valid`, un `@Transactional`, un stub) et explique le message d'erreur avant de le corriger.
4. **Expliquer à voix haute.** Si tu ne peux pas expliquer un choix (pourquoi un record, pourquoi un port), tu ne le maîtrises pas encore.
5. **Un commit par exercice.** Ton historique Git devient ton journal de progression.

## Auto-évaluation

Coche ce que tu sais faire **sans documentation** :

- [ ] Créer un projet Gradle Spring Boot 4 avec Java 21 et lancer `./gradlew test`
- [ ] Écrire une entité JPA avec un id généré et un repository `JpaRepository`
- [ ] Écrire un contrôleur REST avec GET, POST, GET par id, DELETE et les codes 200, 201, 204, 404
- [ ] Valider un corps de requête avec `@Valid` et `@NotBlank`
- [ ] Écrire un `@RestControllerAdvice` qui renvoie des `ProblemDetail`
- [ ] Écrire un test unitaire avec Mockito (`@Mock`, `@InjectMocks`, `verify`, `never`)
- [ ] Écrire un test paramétré (`@ParameterizedTest`)
- [ ] Écrire un test `@DataJpaTest` et un test `@WebMvcTest`
- [ ] Écrire un test d'intégration avec `@SpringBootTest` et `MockMvc`
- [ ] Dessiner le graphe de dépendances des architectures hexagonale et clean
- [ ] Expliquer pourquoi on injecte par constructeur plutôt que par champ
- [ ] Expliquer la différence entre `ProblemDetail` et une réponse `Map` ad hoc
- [ ] Diagnostiquer un test qui échoue avec `UnnecessaryStubbingException`
- [ ] Diagnostiquer un `compileJava` qui échoue avec « no repositories are defined »
- [ ] Lire un rapport de tests Gradle et trouver la cause d'un échec

Si tu as moins de 12 cases cochées à la fin de la semaine 4, refais la semaine où tu bloques.

## Règles de sécurité à respecter

- **Aucun mot de passe dans un fichier versionné.** Utilise une variable d'environnement (`${DB_PASSWORD}`). Les fichiers d'origine de `ntiers` et des autres projets contenaient encore un mot de passe en clair : à changer si c'est un vrai mot de passe.
- **Ne jamais renvoyer un message d'exception technique au client** (voir `java/exceptions-taskmanagers`).

## Limites connues du matériel

- `java/hexagonal-taskmanagers` est volontairement incomplet : c'est l'exercice final.
- Les dépôts sont en mémoire (sauf `ntiers`, en JPA). La persistance réelle est un exercice à part.
- Le formatage suit le style Eclipse (4 espaces), pas google-java-format.
