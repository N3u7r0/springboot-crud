package com.crud.task.controller;

import com.crud.task.entity.TaskEntity;
import com.crud.task.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")   //cors para poder consumir  la api
public class TaskController {

    private final TaskService taskService;

    // Inyección por constructor
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET: traer todas las tareas
    @GetMapping
    public List<TaskEntity> getAllTasks() {
        return taskService.getAllTasks();
    }

    // GET: traer una tarea por id
    @GetMapping("/{id}")
    public Optional<TaskEntity> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    // POST: crear nueva tarea
    @PostMapping
    public TaskEntity createTask(@RequestBody TaskEntity task) {
        return taskService.createTask(task);
    }

    // PUT: actualizar tarea completa
    @PutMapping("/{id}")
    public TaskEntity updateTask(@PathVariable Long id, @RequestBody TaskEntity task) {
        task.setId(id); // aseguro que se actualice la correcta
        return taskService.updateTask(task);
    }

    // DELETE: eliminar tarea por id
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}