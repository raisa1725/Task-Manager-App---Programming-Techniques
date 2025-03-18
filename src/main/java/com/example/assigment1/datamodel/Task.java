package com.example.assigment1.datamodel;

import java.io.Serializable;

public sealed abstract class Task implements Serializable permits SimpleTask, ComplexTask{
    private static int idCounter = 1;
    protected int id;
    protected String name;
    protected String status;

    public Task(String name) {
        this.id = idCounter++;
        this.name = name;
        this.status = "Uncompleted";
    }

    public int getId() {
        return id;
    }

    public static void setIdCounter(int value) {
        idCounter = value;
    }

    // Abstract method
    public abstract int estimateDuration();

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task #" + id + ": " + name;
    }
}
