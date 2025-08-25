package com.example.taskforge.task;

import com.example.taskforge.task.exceptions.TaskNotFoundException;
import com.example.taskforge.task.mapper.TaskMapper;
import com.example.taskforge.task.model.Task;
import com.example.taskforge.task.model.TaskRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repository;

    public ResponseEntity<Task> createTask(TaskRequest taskRequest) {
        try {
            if (taskRequest.getState() == null || taskRequest.getDescription() == null) {
                throw new IllegalArgumentException("Task request fields can not be null");
            }
            if (taskRequest.getDescription().isEmpty()) {
                throw new IllegalArgumentException("Description can not be empty");
            }
            Task task = TaskMapper.requestToEntity(taskRequest);
            Task savedTask = repository.save(task);
            return ResponseEntity.ok(savedTask);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error creating task: " + e.getMessage());
        }
    }

    public ResponseEntity<Task> getTask(String id) throws TaskNotFoundException {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Task ID cannot be null or empty");
        }
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        return ResponseEntity.ok(task);
    }
}
