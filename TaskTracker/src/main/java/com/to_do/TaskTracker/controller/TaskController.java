package com.to_do.TaskTracker.controller;

import com.to_do.TaskTracker.dto.TaskDto;
import com.to_do.TaskTracker.entity.TaskEntity;
import com.to_do.TaskTracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {
    @Autowired
    TaskService taskService;
    @PostMapping("/addtask")
    public String addTask(@RequestBody TaskDto taskDto) {
        taskService.addTask(taskDto);
        return "Task created successfully";
    }
    @PutMapping("/update/{task_id}")
    public String updateTask(@PathVariable String task_id,@RequestBody TaskDto taskDto)   {
        taskService.updateTask(task_id,taskDto);
        return "Task updated successfully";
    }
    @DeleteMapping("/delete/{task_id}")
    public String deleteTask(@PathVariable String task_id) {
        taskService.deleteTask(task_id);
        return "Task deleted successfully";
    }
    @GetMapping("/getalltask")
    public List<TaskEntity> getAllTask(){
        return taskService.getAllTask();
    }
    @PatchMapping("/status/{task_id}")
    public TaskEntity updateTaskStatus(@PathVariable String task_id, @RequestBody TaskDto taskDto){
        return taskService.updateTaskStatus(task_id, taskDto);
    }
    @GetMapping("/status/{taskstatus}")
    public List<TaskEntity> getTasksByStatus(@PathVariable String taskstatus){
        return taskService.getTaskByStatus(taskstatus);
    }
}
