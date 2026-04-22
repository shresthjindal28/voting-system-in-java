package votingsystem;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import votingsystem.ui.LoginFrame;

public class App {
    // Starts the Swing application on the Event Dispatch Thread.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            setSystemLookAndFeel();
            new LoginFrame().setVisible(true);
        });
    }

    // Applies the operating system look and feel when available.
    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            System.out.println("Using default Java look and feel.");
        }
    }
}
