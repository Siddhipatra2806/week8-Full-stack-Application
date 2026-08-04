package com.taskmanager.dto;

import lombok.Data;

@Data
public class UpdateTaskStatusRequest {
    private String status;
}