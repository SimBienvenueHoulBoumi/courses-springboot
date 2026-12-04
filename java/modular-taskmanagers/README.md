# modular-taskmanagers — monolithe modulaire

Une seule application Spring Boot, déployée en un seul artefact, mais dont le code est **découpé en couches explicites** (domaine, application, infrastructure, présentation). C'est un intermédiaire entre le 3-tiers et les architectures strictes.

## Structure

```
src/main/java/com/simdev/modular/
├── ModularTaskmanagersApplication.java     # point d'entrée Spring Boot
├── domain/Task.java                        # entité métier (Java pur)
├── application/TaskService.java            # logique métier (@Service)
├── infrastructure/
│   ├── TaskRepositoryPort.java             # contrat de persistance
│   └── TaskRepositoryImpl.java             # implémentation (@Component, en mémoire)
└── presentation/TaskControllers.java       # contrôleurs REST (@RestController)
```

## Règle de dépendance

```
presentation → application → domain
                  ↓
            infrastructure (via TaskRepositoryPort)
```

Le service dépend de l'interface `TaskRepositoryPort`, pas de l'implémentation. Le contrat est dans le package `infrastructure`, ce qui reste moins strict qu'une architecture hexagonale : on pourrait le déplacer dans `application` pour inverser la dépendance.

## Endpoints

| Méthode | Route         | Rôle                      |
|---------|---------------|---------------------------|
| GET     | `/tasks/`     | Lister toutes les tâches  |
| POST    | `/tasks/`     | Créer une tâche           |
| GET     | `/tasks/{id}` | Récupérer une tâche       |
| DELETE  | `/tasks/{id}` | Supprimer une tâche       |

## Persistance

`TaskRepositoryImpl` stocke les tâches **en mémoire**. Aucune base de données n'est utilisée.

## Lancer le projet

```bash
./gradlew bootRun
```

## Tests

```bash
./gradlew test
```

`ModularTest` vérifie la création d'une tâche et l'attribution de son identifiant.

## Points à retenir

- **Avantage** : une seule application à déployer, avec des responsabilités séparées par package.
- **Limite** : rien n'empêche techniquement un module d'appeler directement un autre module, car tout est dans le même artefact.
