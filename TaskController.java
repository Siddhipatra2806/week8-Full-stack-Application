package com.taskmanager.controller;

import com.taskmanager.dto.CreateTaskRequest;
import com.taskmanager.dto.TaskDto;
import com.taskmanager.entity.User;
import com.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    // This listens for POST requests from your React frontend to create a task
    @PostMapping
    public ResponseEntity<TaskDto> createTask(
            @RequestBody CreateTaskRequest request,
            @AuthenticationPrincipal User currentUser) {
        
        // Pass the request to the Service layer we built earlier
        TaskDto createdTask = taskService.createTask(request, currentUser);
        
        // Return a 201 CREATED status along with the new task data
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }
}