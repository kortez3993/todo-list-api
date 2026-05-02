package org.study.todo.todoapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.study.todo.todoapi.dto.TaskCreateRequest;
import org.study.todo.todoapi.dto.TaskUpdateRequest;
import org.study.todo.todoapi.exception.TaskNotFoundException;
import org.study.todo.todoapi.model.Task;
import org.study.todo.todoapi.service.TaskService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskCreateRequest request){
        Task task = service.createTask(request.getTitle(), request.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam(required = false) Boolean completed){
        List<Task> tasks = service.getAllTasks(completed);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        Optional<Task> getTaskById = service.getTaskById(id);
        if (getTaskById.isEmpty()){
            throw new TaskNotFoundException(id);
        }
        return ResponseEntity.ok(getTaskById.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @Valid @RequestBody TaskUpdateRequest request){
        Task task = service.updateTask(id, request.getTitle(), request.getDescription(), request.getCompleted());
        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        service.deleteTaskById(id);            // внутри сервиса будет проверка и исключение, если нет
        return ResponseEntity.noContent().build();   // статус 204 No Content
    }
}
