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

    @GetMapping()
    public List<TaskModel> getAllTasks() {
        return tasks;
    }

    @PostMapping("/")
    public List<TaskModel> createTask(@RequestBody TaskModel newTask) {
        tasks.add(new TaskModel(newTask.getId(), newTask.getTask(),newTask.getComplete()));
        return tasks;
    }


}