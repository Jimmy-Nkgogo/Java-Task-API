package com.example.task.model;

public class TaskModel {
    private String id;
    private String task;
    private boolean isComplete;

    public TaskModel(String id, String task, boolean isComplete) {
        this.id = id;
        this.task = task;
        this.isComplete = isComplete;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public void setComplete(boolean isComplete) {
        this.isComplete = isComplete;
    }

    public String getId() {
        return this.id;
    }

    public String getTask() {
        return this.task;
    }

    public boolean getComplete() {
        return this.isComplete;
    }
}