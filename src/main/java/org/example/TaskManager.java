package org.example;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TaskManager extends JFrame {
    private JPanel mainPanel;
    private JTextField taskInput;
    private JButton addButton;
    private JList<String> taskList;
    private JLabel counterLabel;
    private JButton deleteButton;

    private DefaultListModel<String> listModel;

    public TaskManager() {
        setContentPane(mainPanel);
        setTitle("Menedżer Zadań");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 400);
        setLocationRelativeTo(null);
        setVisible(true);

        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);
        updateCounter();

        addButton.addActionListener(e -> addTask());
        taskInput.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> removeSelectedTask());
        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    if (taskList.getSelectedIndex() != -1) {
                        removeSelectedTask();
                    }
                }
            }
        });
    }

    private void addTask() {
        String task = taskInput.getText().trim();
        if (task.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Zadanie nie może być puste!",
                    "Błąd walidacji",
                    JOptionPane.ERROR_MESSAGE);
        } else {
            listModel.addElement(task);
            taskInput.setText("");
            updateCounter();
        }
    }

    private void removeSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            listModel.remove(selectedIndex);
            updateCounter();
        }
    }
    private void updateCounter() {
        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManager());
    }
}