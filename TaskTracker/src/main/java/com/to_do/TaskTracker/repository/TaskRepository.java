package com.to_do.TaskTracker.repository;

import com.to_do.TaskTracker.entity.TaskEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository extends MongoRepository<TaskEntity,String> {
    List<TaskEntity> findByTaskStatus(String taskStatus);
}
