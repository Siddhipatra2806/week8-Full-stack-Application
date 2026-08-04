package com.taskmanager.service;

import com.taskmanager.dto.CreateTaskRequest;
import com.taskmanager.dto.TaskDto;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    // Core logic to create a new task
    public TaskDto createTask(CreateTaskRequest request, User currentUser) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStatus("TODO"); // New tasks always start as TODO
        task.setDueDate(request.getDueDate());
        
        // Link the task to the user who created it
        task.setAssigneeId(currentUser.getId()); 

        // Save to PostgreSQL
        Task savedTask = taskRepository.save(task); 
        
        // Return the DTO format to the frontend
        return mapToDto(savedTask); 
    }

    // Helper method to convert the Database Entity into a Frontend DTO
    private TaskDto mapToDto(Task task) {
        TaskDto dto = new TaskDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());
        dto.setDueDate(task.getDueDate());
        dto.setAssigneeId(task.getAssigneeId());
        return dto;
    }
}