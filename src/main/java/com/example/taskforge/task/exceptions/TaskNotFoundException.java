package com.example.taskforge.task.exceptions;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String id) {
        super("Task not found");
    }
}
