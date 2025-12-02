package com.crud.task.service;

import com.crud.task.entity.TaskEntity;
import com.crud.task.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    //declaro la dependencia q usa del repositorio
    private final TaskRepository taskRepository;

    // Inyección de dependencias del constructor
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // metodos CRUD

    //CREAR
    public TaskEntity createTask(TaskEntity task) {
        return taskRepository.save(task);
    }

    // TRAER TODOS
    public List<TaskEntity> getAllTasks() {
        return taskRepository.findAll();
    }

    //TRAER UNO
    public Optional<TaskEntity> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    //ELIMINAR
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    //ACTUALIZAR
    public TaskEntity updateTask(TaskEntity task) {
        //trae la tarea por id
        return taskRepository.findById(task.getId())
                //mapeo la tarea que no se pise los datos
                .map(taskToEdit -> {
                    taskToEdit.setTarea(task.getTarea());
                    taskToEdit.setCompleta(task.getCompleta());

                    return taskRepository.save(taskToEdit);
                })
                //si no encontro la tarea avisa
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND));// estatus404 no se encontro la tarea

    }
}
//conclusion; service es el paso 3, xq recibe los crud pre establecidos del repo y  aca dice cuando y como los maneja