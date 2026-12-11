package main;

// Student ID: 232-35-088

import javax.swing.SwingUtilities;
import ui.ComplaintManagementGUI;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ComplaintManagementGUI();
        });

    }
}