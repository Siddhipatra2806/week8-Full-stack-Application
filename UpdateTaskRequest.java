package com.taskmanager.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UpdateTaskRequest {
    private String title;
    private String description;
    private String priority;
    private LocalDateTime dueDate;
    private Long assigneeId;
}