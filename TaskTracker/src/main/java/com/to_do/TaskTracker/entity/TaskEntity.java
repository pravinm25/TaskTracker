package com.to_do.TaskTracker.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Builder
@Document(value="TaskTracker")
@AllArgsConstructor
@NoArgsConstructor
public class TaskEntity {
    @Id
    private String task_id;
    private String task_description;
    private String taskStatus;
    private LocalDateTime task_createdAt;
    private LocalDateTime task_updatedAt;
}
