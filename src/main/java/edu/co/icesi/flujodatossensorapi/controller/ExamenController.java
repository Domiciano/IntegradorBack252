package edu.co.icesi.flujodatossensorapi.controller;

import edu.co.icesi.flujodatossensorapi.entity.Task;
import edu.co.icesi.flujodatossensorapi.repo.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/tasks")
public class ExamenController {

    @Autowired
    private TaskRepo taskRepo;


    @GetMapping
    public ResponseEntity<?> getAllTasks() {
        return ResponseEntity.ok(taskRepo.findAll());
    }

    // status/todo
    // Para listar las tareas en status ToDO
    // status/doing
    // Para listar las tareas en status Doing
    // status/done
    // Para listar las tareas en status Done
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getTasksByStatus(@PathVariable String status) {
        return ResponseEntity.ok(taskRepo.findByStatus(status));
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task) {
        return ResponseEntity.ok(taskRepo.save(task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        taskRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // /3/doing cambia el estado de la tarea con id 3 a doing
    @PatchMapping("/{id}/{status}")
    public ResponseEntity<?> updateTaskStatus(@PathVariable Long id, @PathVariable String status) {
        Optional<Task> taskOptional = taskRepo.findById(id);
        if (taskOptional.isPresent()) {
            Task task = taskOptional.get();
            task.setStatus(status);
            return ResponseEntity.ok(taskRepo.save(task));
        }
        return ResponseEntity.notFound().build();
    }
}
