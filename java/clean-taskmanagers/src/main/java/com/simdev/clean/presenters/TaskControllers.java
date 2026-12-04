package com.simdev.clean.presenters;

import com.simdev.clean.entities.Task;
import com.simdev.clean.useCases.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
@Tag(name = "Tasks", description = "Gestion des tâches (CRUD)")
public class TaskControllers {

    private final CreateTaskUseCase createTaskUseCase;
    private final GetAllTasksUseCase getAllTasksUseCase;
    private final GetTaskByIdUseCase getTaskByIdUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    public TaskControllers(CreateTaskUseCase createTaskUseCase,
            GetAllTasksUseCase getAllTasksUseCase, GetTaskByIdUseCase getTaskByIdUseCase,
            DeleteTaskUseCase deleteTaskUseCase) {
        this.createTaskUseCase = createTaskUseCase;
        this.getAllTasksUseCase = getAllTasksUseCase;
        this.getTaskByIdUseCase = getTaskByIdUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
    }

    @Operation(summary = "Créer une tâche", description = "Crée une nouvelle tâche à partir des données fournies.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tâche créée avec succès", content = @Content(schema = @Schema(implementation = Task.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "400", description = "Données invalides (nom ou description vide, ou tâche déjà existante)", content = @Content)})
    @PostMapping("/")
    public ResponseEntity<Task> createTask(
            @Parameter(description = "Données de la tâche à créer", required = true, schema = @Schema(implementation = Task.class, example = "{\"name\":\"Acheter du pain\",\"description\":\"Aller à la boulangerie\"}")) @RequestBody Task task) {
        Task created = createTaskUseCase.execute(task.getName(), task.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Lister toutes les tâches", description = "Récupère la liste complète des tâches enregistrées.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des tâches retournée avec succès", content = @Content(schema = @Schema(implementation = Task.class), mediaType = "application/json"))})
    @GetMapping("/")
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(getAllTasksUseCase.execute());
    }

    @Operation(summary = "Récupérer une tâche par son identifiant", description = "Retourne une tâche spécifique identifiée par son ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tâche trouvée", content = @Content(schema = @Schema(implementation = Task.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "Tâche non trouvée", content = @Content)})
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(
            @Parameter(description = "Identifiant de la tâche", required = true, example = "task-1") @PathVariable String id) {
        return getTaskByIdUseCase.execute(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Supprimer une tâche", description = "Supprime une tâche identifiée par son ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tâche supprimée avec succès"),
            @ApiResponse(responseCode = "404", description = "Tâche non trouvée", content = @Content)})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @Parameter(description = "Identifiant de la tâche à supprimer", required = true, example = "task-1") @PathVariable String id) {
        deleteTaskUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
