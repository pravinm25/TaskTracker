package com.to_do.TaskTracker.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class TaskDto {
    @Id
    private String task_id;
    private String task_description;
    private String taskStatus;
    private LocalDateTime task_createdAt;
    private LocalDateTime task_updatedAt;
}
