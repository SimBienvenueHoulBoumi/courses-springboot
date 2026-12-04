# tests-taskmanagers — apprendre à tester une application Spring Boot

Projet d'exercice dont le **but est les tests**. Le domaine est volontairement simple (gestion de tâches) pour que l'attention reste sur les différents types de tests.

## Structure

```
src/main/java/com/simdev/tests/
├── model/Task.java                     # entité JPA
├── record/CreateTaskRequest.java       # corps de requête
├── repository/TaskRepository.java      # accès aux données (JpaRepository)
├── service/TaskService.java            # règles métier (validation, doublons)
└── controller/TaskController.java      # API REST

src/test/java/com/simdev/tests/
├── service/TaskServiceTest.java        # TEST UNITAIRE
├── repository/TaskRepositoryTest.java  # TEST DE SLICE JPA
├── controller/TaskControllerTest.java  # TEST DE SLICE WEB
├── it/TaskApiIT.java                   # TEST D'INTÉGRATION
└── TestsTaskmanagersApplicationTests.java  # le contexte Spring démarre
```

## Les types de tests

| Type | Annotation | Ce qui démarre | Ce qu'on teste | Fichier |
|------|-----------|----------------|----------------|---------|
| Unitaire | `@ExtendWith(MockitoExtension.class)` | rien (pas de Spring) | la logique du service, le repository est un mock | `TaskServiceTest` |
| Slice JPA | `@DataJpaTest` | entités + repositories + H2 | les requêtes et le mapping | `TaskRepositoryTest` |
| Slice web | `@WebMvcTest` | contrôleur + MVC | le HTTP (statuts, JSON), le service est un `@MockitoBean` | `TaskControllerTest` |
| Intégration | `@SpringBootTest` + `@AutoConfigureMockMvc` | tout le contexte | le scénario complet | `TaskApiIT` |

**Règle à retenir** : plus un test démarre de choses, plus il est lent et plus il casse pour des raisons diverses. On écrit beaucoup de tests unitaires, quelques slices, et peu de tests d'intégration.

## Concepts utilisés

- **Mockito** : `@Mock`, `@InjectMocks`, `when(...).thenReturn(...)`, `verify(...)`, `never()`.
- **Tests paramétrés** : `@ParameterizedTest` avec `@NullAndEmptySource` et `@ValueSource` pour tester plusieurs entrées invalides en une fois.
- **AssertJ** : `assertThat(...)`, `assertThatThrownBy(...)`.
- **MockMvc** : simule les requêtes HTTP sans lancer de serveur.
- **Base H2 en mémoire** : les tests n'ont besoin d'aucune installation.

## Piège rencontré pendant la création du projet

Le premier jet de `TaskServiceTest` avait un `@BeforeEach` qui stubbait `findByName`. Les tests de validation s'arrêtent avant d'appeler le repository : Mockito signalait alors un `UnnecessaryStubbingException`. **Solution** : ne stubber que ce qui est utilisé dans chaque test.

## Lancer les tests

```bash
./gradlew test
```

Le rapport HTML est dans `build/reports/tests/test/index.html`, la couverture JaCoCo dans `build/reports/jacoco/test/html/index.html`.

## Lancer l'application

```bash
./gradlew bootRun
```

Console H2 : `http://localhost:8080/h2-console` (JDBC URL : `jdbc:h2:mem:testsdb`, utilisateur `sa`, mot de passe vide).

## Exercices suggérés

1. Ajouter un test qui vérifie qu'un `TaskRepository.save` renvoie une tâche avec un id non nul dans `TaskServiceTest` (avec un mock qui renvoie l'argument).
2. Ajouter un test `@WebMvcTest` pour `GET /tasks/` (liste vide, puis liste avec une tâche).
3. Ajouter un test dans `TaskApiIT` qui vérifie qu'un nom en doublon renvoie 400.
