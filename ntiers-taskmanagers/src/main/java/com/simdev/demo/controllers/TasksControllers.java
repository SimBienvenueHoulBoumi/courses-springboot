package com.simdev.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.simdev.demo.models.Tasks;
import com.simdev.demo.record.TasksDto;
import com.simdev.demo.services.TasksServices;

@RestController
@RequestMapping("/tasks")
@Tag(name = "Tasks", description = "Gestion des tâches (CRUD)")
public class TasksControllers {

    private final TasksServices tasksServices;

    public TasksControllers(TasksServices tasksServices) {
        this.tasksServices = tasksServices;
    }

    @Operation(summary = "Lister toutes les tâches", description = "Récupère la liste complète des tâches enregistrées.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des tâches retournée avec succès", content = @Content(schema = @Schema(implementation = Tasks.class), mediaType = "application/json"))})
    @GetMapping("/")
    public ResponseEntity<List<Tasks>> getAllTasks() {
        return ResponseEntity.ok(tasksServices.getAllTasks());
    }

    @Operation(summary = "Créer une tâche", description = "Crée une nouvelle tâche à partir des données fournies.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tâche créée avec succès", content = @Content(schema = @Schema(implementation = Tasks.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "400", description = "Données invalides (nom ou description vide, ou tâche déjà existante)", content = @Content)})
    @PostMapping("/")
    public ResponseEntity<Tasks> createTask(
            @Parameter(description = "Données de la tâche à créer", required = true, schema = @Schema(implementation = TasksDto.class, example = "{\"name\":\"Acheter du pain\",\"description\":\"Aller à la boulangerie\"}")) @RequestBody TasksDto taskDto) {
        Tasks created = tasksServices.createTask(taskDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Récupérer une tâche par son identifiant", description = "Retourne une tâche spécifique identifiée par son ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tâche trouvée", content = @Content(schema = @Schema(implementation = Tasks.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "Tâche non trouvée", content = @Content)})
    @GetMapping("/{id}")
    public ResponseEntity<Tasks> getTaskById(
            @Parameter(description = "Identifiant de la tâche", required = true, example = "task-1") @PathVariable String id) {
        Optional<Tasks> task = tasksServices.getTaskById(id);
        return task.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Supprimer une tâche", description = "Supprime une tâche identifiée par son ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tâche supprimée avec succès"),
            @ApiResponse(responseCode = "404", description = "Tâche non trouvée", content = @Content)})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @Parameter(description = "Identifiant de la tâche à supprimer", required = true, example = "task-1") @PathVariable String id) {
        tasksServices.deleteOneTask(id);
        return ResponseEntity.noContent().build();
    }
}
