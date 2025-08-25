package com.example.taskforge.task.controller;

import com.example.taskforge.task.TaskService;
import com.example.taskforge.task.exceptions.TaskNotFoundException;
import com.example.taskforge.task.model.Task;
import com.example.taskforge.task.model.TaskRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/")
    public ResponseEntity<Task> createTask(@RequestBody TaskRequest taskRequest){
        return taskService.createTask(taskRequest);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable("id") String id) throws TaskNotFoundException {
        return taskService.getTask(id);
    }
}
