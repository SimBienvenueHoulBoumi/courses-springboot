# hexagonal-taskmanagers — architecture hexagonale (ports et adaptateurs)

Le **domaine** ne dépend d'aucun framework. Les cas d'usage passent par des **ports** (interfaces), et les technologies (web, persistance) sont branchées autour sous forme d'**adaptateurs**.

## Structure

```
src/main/java/com/simdev/hexagonal/
├── HexagonalTaskmanagersApplication.java  # point d'entrée Spring Boot
├── domain/Task.java                       # entité métier, Java pur (aucune annotation Spring)
├── application/
│   ├── TaskPorts.java                     # port d'entrée : cas d'usage exposés
│   ├── TaskRepository.java                # port de sortie : contrat de persistance
│   └── TaskService.java                   # implémentation des cas d'usage
├── infrastructure/TaskRepositoryAdapter.java  # adaptateur de sortie (@Component, en mémoire)
└── presentation/TaskControllers.java      # adaptateur d'entrée (@RestController)
```

## Règle de dépendance

```
presentation → application (ports) ← infrastructure
                    ↓
                 domain
```

Les dépendances pointent **vers le domaine**. La couche `domain` ne connaît ni Spring, ni la base, ni le web.
Pour changer de persistance (JPA, JDBC, MongoDB, mémoire), il suffit d'écrire un nouvel adaptateur qui implémente `TaskRepository`.

## Endpoints

| Méthode | Route         | Rôle                      |
|---------|---------------|---------------------------|
| GET     | `/tasks/`     | Lister toutes les tâches  |
| POST    | `/tasks/`     | Créer une tâche           |
| GET     | `/tasks/{id}` | Récupérer une tâche       |
| DELETE  | `/tasks/{id}` | Supprimer une tâche       |

## État actuel : projet d'exercice inachevé

- `TaskService` est un **squelette** : la validation des entrées est écrite, mais `createTask` renvoie `null` et les autres méthodes renvoient une liste ou un `Optional` vides.
- `TaskRepositoryAdapter` stocke les tâches **en mémoire** (un `HashMap`) : aucune base de données n'est utilisée.
- Les tests vérifient donc la structure et la validation, pas un fonctionnement complet.

## Lancer le projet

```bash
./gradlew bootRun
```

Pas de base de données requise tant que l'adaptateur reste en mémoire.

## Tests

```bash
./gradlew test
```

- `TaskDomainTest` : teste l'entité `Task` seule, sans Spring.
- `TaskServiceTest` : teste la validation de `TaskService` (noms et descriptions vides).
- `TaskRepositoryAdapterTest` : teste la sauvegarde, la recherche par id et par nom, la suppression, les identifiants distincts et le fait que l'adaptateur implémente le port `TaskRepository`.

## Prochaines étapes suggérées

1. Implémenter `TaskService.createTask` et les autres cas d'usage.
2. Brancher `TaskRepository` sur une vraie base (JPA ou JDBC) dans un nouvel adaptateur.
