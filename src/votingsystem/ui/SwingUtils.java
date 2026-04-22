package votingsystem.ui;

import java.awt.Component;
import javax.swing.JOptionPane;

public class SwingUtils {
    // Shows an error dialog with a friendly title.
    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Shows an information dialog with a friendly title.
    public static void showInfo(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Message", JOptionPane.INFORMATION_MESSAGE);
    }

    // Shows a confirmation dialog and returns true when the user confirms.
    public static boolean confirm(Component parent, String message) {
        int choice = JOptionPane.showConfirmDialog(parent, message, "Confirm", JOptionPane.YES_NO_OPTION);
        return choice == JOptionPane.YES_OPTION;
    }
}
