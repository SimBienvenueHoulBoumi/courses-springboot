# exceptions-taskmanagers — gérer les erreurs proprement dans une API Spring Boot

Projet d'exercice dont le **but est la gestion des exceptions**. Le service lève des exceptions métier, un gestionnaire global les traduit en réponses HTTP claires au format **ProblemDetail (RFC 9457)**.

## Structure

```
src/main/java/com/simdev/exceptions/
├── exception/
│   ├── TaskNotFoundException.java     # tâche absente  → 404
│   └── DuplicateTaskException.java    # nom déjà pris  → 409
├── handler/GlobalExceptionHandler.java # traduction de toutes les erreurs
├── service/TaskService.java           # lève les exceptions métier (aucun HTTP ici)
├── controller/TaskController.java     # ne gère aucune erreur lui-même
├── record/TaskRequest.java            # corps de requête validé (@NotBlank)
└── model/Task.java                    # record en mémoire

src/test/java/com/simdev/exceptions/
├── service/TaskServiceTest.java           # unitaire : les bonnes exceptions sont levées
├── handler/GlobalExceptionHandlerTest.java # unitaire : statuts et contenu des réponses
└── controller/TaskControllerTest.java     # slice web : réponses HTTP de bout en bout
```

## Principe central : séparer la détection et la traduction

```
TaskService     → lève TaskNotFoundException      (ne sait rien du HTTP)
TaskController  → ne fait rien de spécial          (laisse remonter)
GlobalExceptionHandler → traduit en 404 / 409 / 400 / 500
```

Avantage : le service reste testable sans HTTP, et toute la politique d'erreur est au même endroit.

## Les réponses d'erreur

Toutes les erreurs sont au format `application/problem+json` :

| Situation | Statut | Exemple de corps |
|-----------|--------|------------------|
| Tâche introuvable | 404 | `{"status":404,"title":"Tâche introuvable","detail":"Tâche introuvable : t1"}` |
| Nom déjà utilisé | 409 | `{"status":409,"title":"Conflit","detail":"Une tâche nommée « Pain » existe déjà"}` |
| Champ vide | 400 | `{"status":400,"title":"Requête invalide","errors":{"name":"Le nom est obligatoire"}}` |
| JSON mal formé | 400 | `{"status":400,"title":"Corps illisible",...}` |
| Erreur inattendue | 500 | `{"status":500,"title":"Erreur interne","detail":"Une erreur inattendue est survenue"}` |

**Point de sécurité** : pour une erreur inattendue, le message technique n'est jamais renvoyé au client. Il est seulement journalisé côté serveur. `GlobalExceptionHandlerTest.unexpectedErrorDoesNotLeakInternalMessage` vérifie ce comportement.

## Lancer le projet

```bash
./gradlew bootRun
```

Exemples avec `curl` :

```bash
curl -i -X POST localhost:8080/tasks -H 'Content-Type: application/json' \
     -d '{"name":"Pain","description":"Boulangerie"}'     # 201
curl -i -X POST localhost:8080/tasks -H 'Content-Type: application/json' \
     -d '{"name":"Pain","description":"Autre"}'           # 409
curl -i -X POST localhost:8080/tasks -H 'Content-Type: application/json' \
     -d '{"name":"","description":"x"}'                   # 400
curl -i localhost:8080/tasks/inconnu                      # 404
```

Le stockage est en mémoire : les données disparaissent à l'arrêt de l'application.

## Lancer les tests

```bash
./gradlew test
```

## Exercices suggérés

1. Ajouter une exception `InvalidTaskException` et la traduire en 422 dans le gestionnaire.
2. Ajouter un test qui vérifie qu'une requête `PUT` inconnue renvoie bien un 404 (ou un 405 si la route n'existe pas).
3. Remplacer le `Map` par un `TaskRepository` JPA et vérifier que les erreurs restent identiques.
