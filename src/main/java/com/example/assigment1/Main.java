package com.example.assigment1;

import com.example.assigment1.datamodel.*;

public class Main {
    public static void main(String[] args) {
        // Create employees
        Employee raisa = new Employee("Raisa");
        Employee ioana = new Employee("Ioana");

        // Create simple tasks
        SimpleTask task1 = new SimpleTask("Design Poster", 10, 16);  // 6 hours
        SimpleTask task2 = new SimpleTask("Write Text", 17, 19);  // 2 hours
        SimpleTask task3 = new SimpleTask("Develop CSS", 10, 17);  // 7 hours

        // Create a complex task (composed of multiple tasks)
        ComplexTask project = new ComplexTask("Implement CSS");
        project.addSubTask(task2);
        project.addSubTask(task3);

        // Assign tasks to employees
        raisa.assignTask(task1);
        ioana.assignTask(project);

        // Mark a task as completed
        task1.setStatus("Completed");

        // Display employees and their tasks
        System.out.println("Employee: " + raisa.getName());
        System.out.println("Assigned Tasks: " + raisa.getAssignTasks());
        System.out.println("Work Duration: " + raisa.calcWorkDuration() + " hours");

        System.out.println("\n");

        System.out.println("Employee: " + ioana.getName());
        System.out.println("Assigned Tasks: " + ioana.getAssignTasks());
        System.out.println("Work Duration: " + ioana.calcWorkDuration() + " hours");
    }
}
