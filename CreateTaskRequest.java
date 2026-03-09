package com.minijira.taskmanager.dto;

import lombok.Data;

@Data
public class CreateTaskRequest {
    private Long departmentId;
    private String title;
    private String description;
}