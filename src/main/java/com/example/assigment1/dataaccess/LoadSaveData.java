package com.example.assigment1.dataaccess;

import com.example.assigment1.datamodel.Employee;
import com.example.assigment1.datamodel.Task;

import java.io.*;
import java.util.List;

public class LoadSaveData {
    private static final String FILE_NAME = "data.ser";

    public static void saveData(List<Employee> employees, List<Task> tasks) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(employees);
            out.writeObject(tasks);
            int lastEmployeeId = employees.stream().mapToInt(Employee::getId).max().orElse(1);
            int lastTaskId = tasks.stream().mapToInt(Task::getId).max().orElse(1);
            out.writeInt(lastEmployeeId + 1);
            out.writeInt(lastTaskId + 1);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static Object[] loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No previous data found.");
            return new Object[]{null, null};
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            List<Employee> employees = (List<Employee>) in.readObject();
            List<Task> tasks = (List<Task>) in.readObject();
            int lastEmployeeId = in.readInt();
            int lastTaskId = in.readInt();
            Employee.setIdCounter(lastEmployeeId);
            Task.setIdCounter(lastTaskId);
            System.out.println("Data loaded successfully.");
            return new Object[]{employees, tasks};
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return new Object[]{null, null};
        }
    }
}
