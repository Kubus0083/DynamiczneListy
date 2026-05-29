package org.example;

import javax.swing.*;

public class ShoppingListApp extends JFrame {
    private JPanel mainPanel;
    private JTextField itemInput;
    private JButton addButton;
    private JList<String> itemsList;
    private JButton deleteButton;

    private DefaultListModel<String> listModel;

    public ShoppingListApp() {
        setContentPane(mainPanel);
        setTitle("Lista Zakupów");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setVisible(true);

        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        addButton.addActionListener(e -> {
            String text = itemInput.getText().trim();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
                itemInput.requestFocus();
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Wybierz element do usunięcia!", "Błąd", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ShoppingListApp());
    }
}