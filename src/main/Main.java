
package main;

import javax.swing.SwingUtilities;
import gui.DashboardFrame;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new DashboardFrame();
        });
    }
}
