package com.example.assigment1.datamodel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee implements Serializable {
    private static int idCounter = 1;
    private int id;
    private String name;
    private List<Task> assignTasks;

    public Employee(String name) {
        this.id = idCounter++;
        this.name = name;
        this.assignTasks = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public static void setIdCounter(int value) {
        idCounter = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Task> getAssignTasks() {
        return assignTasks;
    }

    public void setAssignTasks(List<Task> assignTasks) {
        this.assignTasks = assignTasks;
    }

    // Total work hours of completed tasks
    public int calcWorkDuration() {
        return assignTasks.stream()
                .filter(task -> "Completed".equals(task.getStatus()))
                .mapToInt(Task::estimateDuration)
                .sum();
    }

    public void assignTask(Task task) {
        assignTasks.add(task);
    }

    @Override
    public String toString() {
        return "Employee: " + name;
    }

}
