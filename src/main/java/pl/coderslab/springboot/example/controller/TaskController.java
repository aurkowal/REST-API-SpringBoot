package pl.coderslab.springboot.example.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.springboot.example.Entity.Task;
import pl.coderslab.springboot.example.repository.TaskRepository;

import java.util.Optional;

@RestController
@RequestMapping("/task")
public class TaskController {
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Operation(summary = "Find task in database", description = "Finds task in database by specifying its id",
            tags = {"task"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation"),
            @ApiResponse(responseCode = "404", description = "Cannot find a task")})

    @GetMapping("/{id}")
    public Task findById(@PathVariable("id") Long id, HttpServletResponse response) {
        Optional<Task> task = taskRepository.findById(id);
        if (task.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }
        response.setStatus(HttpServletResponse.SC_OK);
        return task.get();
    }

    @Operation(summary = "Create a new task", description = "Creates a new task specified in request body",
            tags = {"task"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "successful operation")})
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Task add(@RequestBody Task task, HttpServletResponse response) {
//        response.setStatus(HttpServletResponse.SC_CREATED);
        taskRepository.save(task);
        return task;
    }

    @Operation(summary = "Update a task", description = "Update a task specified by id with data specified in request body",
            tags = {"task"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "successful operation"),
            @ApiResponse(responseCode = "404", description = "Cannot find a task")})

    @PutMapping("/{id}")
    public Task update(@RequestBody Task task, @PathVariable("id") Long id, HttpServletResponse response) {
        Optional<Task> toUpdate = taskRepository.findById(id);
        if (toUpdate.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }
        Task taskToUpdate = toUpdate.get();
        taskToUpdate.setTitle(task.getTitle());
        taskToUpdate.setDescription(task.getDescription());
        taskRepository.save(taskToUpdate);
        response.setStatus(HttpServletResponse.SC_OK);
        return taskToUpdate;
    }

    @Operation(summary = "Delete a task", description = "Delete a task specified by id",
            tags = {"task"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "successful operation"),
            @ApiResponse(responseCode = "404", description = "Cannot find a task")})

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id, HttpServletResponse response) {
        Optional<Task> toDelete = taskRepository.findById(id);
        if (toDelete.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        } else {
            taskRepository.deleteById(id);
            response.setStatus(HttpServletResponse.SC_OK);
        }
    }
}