package com.example.taskforge.task.mapper;

import com.example.taskforge.task.model.Task;
import com.example.taskforge.task.model.TaskRequest;

public class TaskMapper {

    public static Task requestToEntity(TaskRequest request){
        return Task.builder()
                .description(request.getDescription())
                .state(request.getState())
                .build();
    }

}
