# clean-taskmanagers — clean architecture

Les règles métier sont au centre (**entités**), entourées de **cas d'usage**, puis d'**adaptateurs** d'interface et de **frameworks**. Les couches intérieures ne connaissent jamais les couches extérieures.

## Structure

```
src/main/java/com/simdev/clean/
├── CleanTaskmanagersApplication.java   # point d'entrée Spring Boot
├── entities/Task.java                  # entité : règles métier, sans framework
├── useCases/                           # un cas d'usage par fichier
│   ├── CreateTaskUseCase.java
│   ├── GetAllTasksUseCase.java
│   ├── GetTaskByIdUseCase.java
│   └── DeleteTaskUseCase.java
├── interfaces/TaskRepositoryPort.java  # contrat de persistance (port)
├── frameworks/TaskRepositoryImpl.java  # implémentation du port (@Component, en mémoire)
└── presenters/TaskControllers.java     # contrôleurs REST (@RestController)
```

## Règle de dépendance

```
frameworks / presenters  →  interfaces (ports)  →  useCases  →  entities
```

Chaque couche ne dépend que de la couche située plus à l'intérieur. Les cas d'usage reçoivent le port `TaskRepositoryPort` par injection de constructeur. Ils ne voient jamais l'implémentation.

## Endpoints

| Méthode | Route         | Cas d'usage           |
|---------|---------------|-----------------------|
| GET     | `/tasks/`     | `GetAllTasksUseCase`  |
| POST    | `/tasks/`     | `CreateTaskUseCase`   |
| GET     | `/tasks/{id}` | `GetTaskByIdUseCase`  |
| DELETE  | `/tasks/{id}` | `DeleteTaskUseCase`   |

## Persistance

`TaskRepositoryImpl` stocke les tâches **en mémoire** (un `HashMap`). Le commentaire du code indique qu'une vraie application étendrait `JpaRepository`. Les données disparaissent donc à l'arrêt de l'application.

Les identifiants sont créés dès la construction de `Task` (UUID), ce qui permet de les utiliser avant la sauvegarde.

## Lancer le projet

```bash
./gradlew bootRun
```

Pas de base de données requise.

## Tests

```bash
./gradlew test
```

`EntityTest` vérifie que l'entité `Task` reçoit un identifiant et conserve son nom et sa description.

## Points à retenir

- **Avantage** : le métier est testable sans Spring, et on peut changer le framework ou la base sans toucher aux cas d'usage.
- **Coût** : plus de fichiers et de couches que les autres approches, pour une application aussi simple.
