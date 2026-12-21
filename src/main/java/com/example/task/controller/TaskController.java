package com.example.task.controller;

import com.example.task.model.TaskModel;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TaskController {
    List<TaskModel> tasks = new ArrayList<>();

    public TaskController() {
        tasks.add(new TaskModel("1","Wake up",true));
        tasks.add(new TaskModel("2","Brush Teeth",true));
    }

    @GetMapping("/")
    public List<TaskModel> getAllTasks() {
        return tasks;
    }

    @GetMapping("/{id}")
    public TaskModel getTask(@PathVariable String id) {
        for (TaskModel task: tasks) {
            if (task.getId().equals(id)) {
                return  task;
            }
        }
        return null;
    }

    @PostMapping("/")
    public List<TaskModel> createTask(@RequestBody TaskModel newTask) {
        for (TaskModel task: tasks) {
            if (task.getId().equals(newTask.getId())) {
                return tasks;
            }
        }

        tasks.add(new TaskModel(newTask.getId(),  newTask.getTask(),newTask.getComplete()));
        return tasks;
    }

    @PutMapping("/{id}")
    public List<TaskModel> updateTask(@PathVariable String id, @RequestBody TaskModel updatedTask) {

        for(TaskModel task : tasks) {
            if (task.getId().equals(id)) {
                task.setTask(updatedTask.getTask());
                task.setComplete(updatedTask.getComplete());
            }
            return tasks;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public List<TaskModel> deleteTask(@PathVariable String id) {

        tasks.removeIf(taskModel -> taskModel.getId().equalsIgnoreCase(id));
        return tasks;

    }

}