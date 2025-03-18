package com.example.assigment1.datamodel;

import java.util.ArrayList;
import java.util.List;

public non-sealed class ComplexTask extends Task {
    private List<Task> tasks;

    public ComplexTask(String name) {
        super(name);
        this.tasks = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void addSubTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getSubTasks() {
        return tasks;
    }

    @Override
    public int estimateDuration() {
        return tasks.stream().mapToInt(Task::estimateDuration).sum();
    }

    @Override
    public String toString() {
        return "Complex Task: " + name + " (subtasks: " + tasks.size() + ")";
    }

}
