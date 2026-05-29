package org.example;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            ShoppingListApp shoppingApp = new ShoppingListApp();
            shoppingApp.setLocation(150, 150);
            TaskManager taskManagerApp = new TaskManager();


        });
    }
}