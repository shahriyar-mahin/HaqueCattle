
package main;

import javax.swing.SwingUtilities;
import gui.DashboardFrame;
import util.FileHandler;

public class Main {

    public static void main(String[] args) {

        // Load previously saved data
        FileHandler.loadData();

        // Open Dashboard
        SwingUtilities.invokeLater(() -> {
            new DashboardFrame();
        });
    }
}
