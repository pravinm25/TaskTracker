package com.to_do.TaskTracker.service;

import com.to_do.TaskTracker.dto.TaskDto;
import com.to_do.TaskTracker.entity.TaskEntity;
import com.to_do.TaskTracker.repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    TaskRepository taskRepository;
    public void addTask(TaskDto taskDto){
        TaskEntity taskEntity= TaskEntity.builder()
                .task_description(taskDto.getTask_description())
                .taskStatus(taskDto.getTaskStatus())
                .task_createdAt(LocalDateTime.now())
                .task_updatedAt(LocalDateTime.now())
                .build();
        taskRepository.save(taskEntity);
    }

    public void updateTask(String task_id, TaskDto taskDto){
        TaskEntity exisitingTask = taskRepository.findById(task_id)
                .orElseThrow(()->new RuntimeException("Task not found"));

        TaskEntity updatedTask = TaskEntity.builder()
                .task_id(exisitingTask.getTask_id())
                .task_description(taskDto.getTask_description())
                .taskStatus(taskDto.getTaskStatus())
                .task_createdAt(exisitingTask.getTask_createdAt())
                .task_updatedAt(LocalDateTime.now())
                .build();

        taskRepository.save(updatedTask);
    }

    public void deleteTask(String task_id){
        TaskEntity taskEntity = taskRepository.findById(task_id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
            taskRepository.delete(taskEntity);

    }

    public List<TaskEntity> getAllTask(){
        List<TaskEntity> taskEntity = taskRepository.findAll();
        return taskEntity;
    }

    public TaskEntity updateTaskStatus(String task_id, TaskDto taskDto){
        TaskEntity existingEntity=taskRepository.findById(task_id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        TaskEntity updatedTask = TaskEntity.builder()
                .task_id(existingEntity.getTask_id())
                .task_description(existingEntity.getTask_description())
                .taskStatus(taskDto.getTaskStatus())
                .task_createdAt(existingEntity.getTask_createdAt())
                .task_updatedAt(LocalDateTime.now())
                .build();

                return taskRepository.save(updatedTask);
    }

    public List<TaskEntity> getTaskByStatus(String taskStatus){
        return taskRepository.findByTaskStatus(taskStatus);
    }
}
