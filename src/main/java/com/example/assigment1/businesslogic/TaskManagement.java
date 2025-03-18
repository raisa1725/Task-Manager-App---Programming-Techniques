package com.example.assigment1.businesslogic;

import com.example.assigment1.dataaccess.LoadSaveData;
import com.example.assigment1.datamodel.Employee;
import com.example.assigment1.datamodel.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskManagement {
    private List<Employee> employees;
    private List<Task> tasks;

    // Load data
    public TaskManagement() {
        Object[] loadedData = LoadSaveData.loadData();
        this.employees = (loadedData[0] != null) ? (List<Employee>) loadedData[0] : new ArrayList<>();
        this.tasks = (loadedData[1] != null) ? (List<Task>) loadedData[1] : new ArrayList<>();
    }

    // Add Employee + Save
    public void addEmployee(String name) {
        employees.add(new Employee(name));
        LoadSaveData.saveData(employees, tasks);
        System.out.println("Employee added: " + name);
    }

    // Add Task + Save
    public void addTask(Task task) {
        tasks.add(task);
        LoadSaveData.saveData(employees, tasks);
        System.out.println("Task added: " + task.getName());
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public boolean changeTaskStatus(int taskId, String newStatus) {
        for (Task task : tasks) {
            if (task.getId() == taskId) {
                if (!newStatus.equals("Completed") && !newStatus.equals("Uncompleted")) {
                    System.out.println("Invalid status. Choose 'Completed' or 'Uncompleted'.");
                    return false;
                }
                task.setStatus(newStatus);
                LoadSaveData.saveData(employees, tasks);
                System.out.println("Task #" + taskId + " status changed to: " + newStatus);
                return true;
            }
        }
        System.out.println("Task ID " + taskId + " not found.");
        return false;
    }

    public boolean assignTaskToEmployee(String employeeName, int taskId) {
        Employee selectedEmployee = null;
        Task selectedTask = null;

        for (Employee emp : employees) {
            if (emp.getName().equalsIgnoreCase(employeeName)) {
                selectedEmployee = emp;
                break;
            }
        }

        for (Task task : tasks) {
            if (task.getId() == taskId) {
                selectedTask = task;
                break;
            }
        }

        if (selectedEmployee == null) {
            System.out.println("Employee '" + employeeName + "' not found.");
            return false;
        }

        if (selectedTask == null) {
            System.out.println("Task ID " + taskId + " not found.");
            return false;
        }

        // Assign Task to Employee
        selectedEmployee.assignTask(selectedTask);
        LoadSaveData.saveData(employees, tasks);

        System.out.println("Task '" + selectedTask.getName() + "' assigned to Employee '" + selectedEmployee.getName() + "'.");
        return true;
    }

    public int calculateEmployeeWorkHours(String employeeName) {
        for (Employee emp : employees) {
            if (emp.getName().equalsIgnoreCase(employeeName)) {
                int workHours = emp.calcWorkDuration();
                System.out.println(employeeName + " worked for " + workHours + " hours");
                return workHours;
            }
        }
        System.out.println("Employee '" + employeeName + "' not found.");
        return -1;
    }

}
