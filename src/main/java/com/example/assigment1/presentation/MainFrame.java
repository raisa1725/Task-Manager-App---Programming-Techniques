package com.example.assigment1.presentation;

import com.example.assigment1.businesslogic.TaskManagement;
import com.example.assigment1.datamodel.ComplexTask;
import com.example.assigment1.datamodel.Employee;
import com.example.assigment1.datamodel.SimpleTask;
import com.example.assigment1.datamodel.Task;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private TaskManagement taskManager;
    private JPanel contentPanel;

    public MainFrame() {
        taskManager = new TaskManagement();

        setTitle("Task Management System");
        setSize(850, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create button panel on left
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(7, 1,5,5));
        buttonPanel.setPreferredSize(new Dimension(200, 500));

        // Create buttons
        JButton addEmployeeBtn = new JButton("Add Employee");
        JButton addTaskBtn = new JButton("Add Task");
        JButton viewEmployeesBtn = new JButton("View Employees");
        JButton viewTasksBtn = new JButton("View Tasks");
        JButton changeStatusBtn = new JButton("Change Status Task");
        JButton assignTaskBtn = new JButton("Assign Task to Employee");
        JButton workHoursBtn = new JButton("Calculate Work Hours");

        // Add button
        addEmployeeBtn.addActionListener(e -> addEmployee());
        addTaskBtn.addActionListener(e -> addTask());
        viewEmployeesBtn.addActionListener(e -> showEmployees());
        viewTasksBtn.addActionListener(e -> showTasks());
        changeStatusBtn.addActionListener(e -> changeTaskStatus());
        assignTaskBtn.addActionListener(e -> assignTask());
        workHoursBtn.addActionListener(e -> workHours());

        buttonPanel.add(addEmployeeBtn);
        buttonPanel.add(addTaskBtn);
        buttonPanel.add(viewEmployeesBtn);
        buttonPanel.add(viewTasksBtn);
        buttonPanel.add(changeStatusBtn);
        buttonPanel.add(assignTaskBtn);
        buttonPanel.add(workHoursBtn);

        // Create panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new CardLayout());

        // Add panels to frame
        add(buttonPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        setVisible(true);
    }
    /**
    // Buttons
    private JButton createSmallButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(150, 40));
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        return button;
    }*/

    // Add Employee
    private void addEmployee() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        JLabel nameLabel = new JLabel("Enter Employee Name:");
        JTextField nameField = new JTextField(15);
        JButton saveBtn = new JButton("Save");
        saveBtn.setPreferredSize(new Dimension(100, 30));

        saveBtn.addActionListener(e -> {
            String name = nameField.getText();
            if (!name.isEmpty()) {
                taskManager.addEmployee(name);
                JOptionPane.showMessageDialog(this, "Employee added!");
                nameField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter a name!");
            }
        });

        panel.add(new JLabel("Enter Employee Name:"));
        panel.add(nameField);
        panel.add(saveBtn);

        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Add Task
    private void addTask() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel taskLabel = new JLabel("Select Task Type:");
        JButton simpleTaskBtn = new JButton("Create Simple Task");
        JButton complexTaskBtn = new JButton("Create Complex Task");

        simpleTaskBtn.setPreferredSize(new Dimension(200, 40));
        complexTaskBtn.setPreferredSize(new Dimension(200, 40));

        simpleTaskBtn.addActionListener(e -> simpleTask());
        complexTaskBtn.addActionListener(e -> complexTask());

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(taskLabel, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(simpleTaskBtn, gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(complexTaskBtn, gbc);

        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Simple Task
    private void simpleTask() {
        contentPanel.removeAll();

        JPanel panelS = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        JLabel nameLabel = new JLabel("Task Name:");
        JTextField nameFieldS = new JTextField(15);
        JLabel startHourLabel = new JLabel("Start Hour:");
        JTextField startHourField = new JTextField(5);
        JLabel endHourLabel = new JLabel("End Hour:");
        JTextField endHourField = new JTextField(5);
        JButton saveBtnS = new JButton("Save Task");
        saveBtnS.setPreferredSize(new Dimension(100, 30));

        saveBtnS.addActionListener(e -> {
            String name = nameFieldS.getText();
            try {
                int startHour = Integer.parseInt(startHourField.getText());
                int endHour = Integer.parseInt(endHourField.getText());

                if (!name.isEmpty() && startHour >= 0 && endHour > startHour) {
                    taskManager.addTask(new SimpleTask(name, startHour, endHour));
                    JOptionPane.showMessageDialog(this, "Simple Task added!");
                    addTask();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid input!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numbers!");
            }
        });

        panelS.add(new JLabel("Task Name:"));
        panelS.add(nameFieldS);
        panelS.add(new JLabel("Start Hour:"));
        panelS.add(startHourField);
        panelS.add(new JLabel("End Hour:"));
        panelS.add(endHourField);
        panelS.add(saveBtnS);

        contentPanel.add(panelS);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Complex Task
    private void complexTask() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Complex Task Name:");
        JTextField nameField = new JTextField(15);

        JLabel simpleTaskLabel = new JLabel("Optional: Add a Simple Task");
        JTextField simpleTaskNameField = new JTextField(15);
        JTextField startHourField = new JTextField(5);
        JTextField endHourField = new JTextField(5);

        JLabel complexTaskLabel = new JLabel("Optional: Select Existing Complex Task");
        JComboBox<String> complexTaskDropdown = new JComboBox<>();

        complexTaskDropdown.addItem("None");

        for (Task task : taskManager.getTasks()) {
            if (task instanceof ComplexTask) {
                complexTaskDropdown.addItem(task.getName());
            }
        }

        JButton saveBtn = new JButton("Save Complex Task");
        saveBtn.setPreferredSize(new Dimension(150, 30));

        saveBtn.addActionListener(e -> {
            String complexTaskName = nameField.getText().trim();
            String simpleTaskName = simpleTaskNameField.getText().trim();
            String selectedComplexTaskName = (String) complexTaskDropdown.getSelectedItem();

            if (complexTaskName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complex Task name is required!");
                return;
            }

            ComplexTask newComplexTask = new ComplexTask(complexTaskName);

            if (!simpleTaskName.isEmpty()) {
                try {
                    int startHour = Integer.parseInt(startHourField.getText());
                    int endHour = Integer.parseInt(endHourField.getText());
                    if (startHour >= 0 && endHour > startHour) {
                        SimpleTask newSimpleTask = new SimpleTask(simpleTaskName, startHour, endHour);
                        newComplexTask.addSubTask(newSimpleTask);
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid Start/End Time for Simple Task!");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Start and End Hours must be numbers!");
                    return;
                }
            }

            if (!selectedComplexTaskName.equals("None")) {
                for (Task task : taskManager.getTasks()) {
                    if (task instanceof ComplexTask && task.getName().equals(selectedComplexTaskName)) {
                        newComplexTask.addSubTask(task);
                        break;
                    }
                }
            }

            taskManager.addTask(newComplexTask);
            JOptionPane.showMessageDialog(this, "Complex Task added successfully!");
            addTask();
        });

        gbc.gridx = 0; gbc.gridy = 0; panel.add(nameLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(simpleTaskLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; panel.add(simpleTaskNameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Start Hour:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; panel.add(startHourField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("End Hour:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; panel.add(endHourField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panel.add(complexTaskLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 4; panel.add(complexTaskDropdown, gbc);

        gbc.gridx = 1; gbc.gridy = 5; panel.add(saveBtn, gbc);

        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Show Employees
    private void showEmployees() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new BorderLayout());
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));

        List<Employee> employees = taskManager.getEmployees();
        if (employees.isEmpty()) {
            textArea.setText("No employees found.");
        } else {
            textArea.append("ID   | Name\n");
            textArea.append("------------------------\n");
            for (Employee emp : employees) {
                textArea.append(emp.getId() + "   |  " + emp.getName() + "\n");
            }
        }

        panel.add(new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED));
        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Show Tasks
    private void showTasks() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new BorderLayout());
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));

        List<Task> tasks = taskManager.getTasks();
        List<Employee> employees = taskManager.getEmployees();

        if (tasks.isEmpty()) {
            textArea.setText("No tasks found.");
        } else {
            textArea.append("ID   | Type           | Status            | Name                       | Assigned Employee\n");
            textArea.append("-------------------------------------------------------------------------------------------------------\n");

            tasks.stream()
                    .sorted((t1, t2) -> Integer.compare(t1.getId(), t2.getId()))
                    .forEach(task -> {
                        String assignedEmployee = "None";
                        for (Employee emp : employees) {
                            if (emp.getAssignTasks().contains(task)) {
                                assignedEmployee = emp.getName();
                                break;
                            }
                        }

                        textArea.append(
                                String.format("%-4d | %-10s | %-12s | %-20s | %s\n",
                                        task.getId(),
                                        (task instanceof SimpleTask ? "SimpleTask" : "ComplexTask"),
                                        task.getStatus(),
                                        task.getName(),
                                        assignedEmployee)
                        );
                    });
        }

        panel.add(new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED), BorderLayout.CENTER);
        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }


    // Change Task Status
    private void changeTaskStatus() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel selectTaskLabel = new JLabel("Select Task:");
        JComboBox<Task> taskDropdown = new JComboBox<>();
        taskDropdown.addItem(null);

        for (Task task : taskManager.getTasks()) {
            taskDropdown.addItem(task);
        }

        JLabel statusLabel = new JLabel("Select New Status:");
        JCheckBox completedCheckBox = new JCheckBox("Completed");
        JCheckBox uncompletedCheckBox = new JCheckBox("Uncompleted");

        completedCheckBox.addActionListener(e -> {
            if (completedCheckBox.isSelected()) uncompletedCheckBox.setSelected(false);
        });

        uncompletedCheckBox.addActionListener(e -> {
            if (uncompletedCheckBox.isSelected()) completedCheckBox.setSelected(false);
        });

        JButton saveBtn = new JButton("Update Status");
        saveBtn.setPreferredSize(new Dimension(150, 30));

        saveBtn.addActionListener(e -> {
            Task selectedTask = (Task) taskDropdown.getSelectedItem();
            if (selectedTask == null) {
                JOptionPane.showMessageDialog(this, "Please select a task.");
                return;
            }

            String newStatus = completedCheckBox.isSelected() ? "Completed" : "Uncompleted";

            boolean success = taskManager.changeTaskStatus(selectedTask.getId(), newStatus);
            if (success) {
                JOptionPane.showMessageDialog(this, "Task status updated successfully!");
                showTasks();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update task status.");
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; panel.add(selectTaskLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; panel.add(taskDropdown, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(statusLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; panel.add(completedCheckBox, gbc);
        gbc.gridx = 1; gbc.gridy = 2; panel.add(uncompletedCheckBox, gbc);

        gbc.gridx = 1; gbc.gridy = 3; panel.add(saveBtn, gbc);

        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }


    // Assign Tasks to Employees
    private void assignTask() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel selectEmployeeLabel = new JLabel("Select Employee:");
        JComboBox<Employee> employeeDropdown = new JComboBox<>();
        employeeDropdown.addItem(null);

        JLabel selectTaskLabel = new JLabel("Select Task:");
        JComboBox<Task> taskDropdown = new JComboBox<>();
        taskDropdown.addItem(null);

        for (Employee emp : taskManager.getEmployees()) {
            employeeDropdown.addItem(emp);
        }

        for (Task task : taskManager.getTasks()) {
            taskDropdown.addItem(task);
        }

        JButton assignBtn = new JButton("Assign Task");
        assignBtn.setPreferredSize(new Dimension(150, 30));

        assignBtn.addActionListener(e -> {
            if (employeeDropdown.getSelectedItem() == null || taskDropdown.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Please select an employee and a task.");
                return;
            }

            Employee selectedEmployee = (Employee) employeeDropdown.getSelectedItem();
            Task selectedTask = (Task) taskDropdown.getSelectedItem();

            boolean success = taskManager.assignTaskToEmployee(selectedEmployee.getName(), selectedTask.getId());
            if (success) {
                JOptionPane.showMessageDialog(this, "Task assigned successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to assign task.");
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; panel.add(selectEmployeeLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; panel.add(employeeDropdown, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(selectTaskLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; panel.add(taskDropdown, gbc);

        gbc.gridx = 1; gbc.gridy = 2; panel.add(assignBtn, gbc);

        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Calculate Work Hours
    private void workHours() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel selectEmployeeLabel = new JLabel("Select Employee:");
        JComboBox<Employee> employeeDropdown = new JComboBox<>();
        employeeDropdown.addItem(null);

        for (Employee emp : taskManager.getEmployees()) {
            employeeDropdown.addItem(emp);
        }

        JButton calculateBtn = new JButton("Calculate Hours");
        calculateBtn.setPreferredSize(new Dimension(150, 30));

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.BOLD, 14));

        calculateBtn.addActionListener(e -> {
            Employee selectedEmployee = (Employee) employeeDropdown.getSelectedItem();
            if (selectedEmployee == null) {
                JOptionPane.showMessageDialog(this, "Please select an employee.");
                return;
            }

            int totalHours = taskManager.calculateEmployeeWorkHours(selectedEmployee.getName());
            if (totalHours >= 0) {
                resultArea.setText("Total Work Hours for " + selectedEmployee.getName() + ": " + totalHours);
            } else {
                resultArea.setText("Error calculating work hours.");
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; panel.add(selectEmployeeLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; panel.add(employeeDropdown, gbc);

        gbc.gridx = 1; gbc.gridy = 1; panel.add(calculateBtn, gbc);
        gbc.gridx = 1; gbc.gridy = 2; panel.add(resultArea, gbc);

        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
