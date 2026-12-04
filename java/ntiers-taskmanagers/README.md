# taskmanagers — architecture 3-tiers

Implémentation de référence du gestionnaire de tâches, en **architecture 3-tiers** classique : Controller → Service → Repository (JPA) → base de données.
C'est la version de départ à laquelle on compare les trois autres architectures du dossier `courses/`.

## Structure

```
src/main/java/com/simdev/demo/
├── TaskmanagersApplication.java      # point d'entrée Spring Boot
├── controllers/TasksControllers.java # couche web (@RestController)
├── services/TasksServices.java       # logique métier (@Service)
├── repository/TasksRepository.java   # accès aux données (extends JpaRepository)
├── models/Tasks.java                 # entité JPA (@Entity)
├── record/TasksDto.java              # DTO d'entrée (record)
├── exceptions/                       # DomainException, GlobalExceptionHandler
└── config/OpenApiConfig.java         # documentation OpenAPI / Swagger
```

## Flux d'une requête

```
HTTP → TasksControllers → TasksServices → TasksRepository (JPA) → PostgreSQL
```

Le contrôleur reçoit la requête et délègue ; le service porte les règles métier ; le repository parle à la base.
Ici, **l'entité JPA `Tasks` est utilisée partout** : elle n'est pas isolée du framework.

## Endpoints

| Méthode | Route         | Rôle                      |
|---------|---------------|---------------------------|
| GET     | `/tasks/`     | Lister toutes les tâches  |
| POST    | `/tasks/`     | Créer une tâche           |
| GET     | `/tasks/{id}` | Récupérer une tâche       |
| DELETE  | `/tasks/{id}` | Supprimer une tâche       |

## Lancer le projet

Prérequis : Java 21, PostgreSQL sur `127.0.0.1:5432` avec une base `taskmanager` et l'utilisateur `dev`.

```bash
export DB_PASSWORD='mot-de-passe-de-dev'   # ne jamais le committer
./gradlew bootRun
```

Documentation Swagger : `http://localhost:8080/swagger-ui.html`

## Tests

```bash
./gradlew test
```

Les tests d'intégration (`it/`) utilisent une base H2 en mémoire (`src/test/resources/application.yml`), donc PostgreSQL n'est pas nécessaire pour les lancer.
Rapport de couverture JaCoCo généré dans `build/reports/jacoco/`.

## Points à retenir

- **Avantage** : simple et rapide à mettre en place.
- **Limite** : couplage fort. Le domaine dépend de JPA et de Spring, donc on le teste surtout en intégration.
- **À comparer** : `hexagonal-taskmanagers`, `clean-taskmanagers` et `modular-taskmanagers` isolent progressivement le métier du framework.
