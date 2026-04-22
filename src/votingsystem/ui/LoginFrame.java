package votingsystem.ui;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import votingsystem.dao.UserDAO;
import votingsystem.model.User;

public class LoginFrame extends JFrame {
    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private final UserDAO userDAO = new UserDAO();

    // Builds the login window and its controls.
    public LoginFrame() {
        setTitle("Voting System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 240);
        setLocationRelativeTo(null);
        add(createTitle(), BorderLayout.NORTH);
        add(createForm(), BorderLayout.CENTER);
    }

    // Creates the title area for the login window.
    private JLabel createTitle() {
        JLabel title = new JLabel("Voting System", JLabel.CENTER);
        title.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 0, 8, 0));
        return title;
    }

    // Creates the username, password, and button form.
    private JPanel createForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addLabelAndField(panel, gbc, 0, "Username:", usernameField);
        addLabelAndField(panel, gbc, 1, "Password:", passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(event -> handleLogin());
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(loginButton, gbc);

        getRootPane().setDefaultButton(loginButton);
        return panel;
    }

    // Adds one label and text field row to the form.
    private void addLabelAndField(JPanel panel, GridBagConstraints gbc, int row, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    // Validates input and opens the correct dashboard after login.
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isBlank() || password.isBlank()) {
            SwingUtils.showError(this, "Please enter username and password.");
            return;
        }
        try {
            User user = userDAO.login(username, password);
            if (user == null) {
                SwingUtils.showError(this, "Invalid username or password.");
                return;
            }
            openDashboard(user);
        } catch (SQLException exception) {
            SwingUtils.showError(this, "Database error: " + exception.getMessage());
        }
    }

    // Opens the admin or voter dashboard based on the user's role.
    private void openDashboard(User user) {
        dispose();
        if (user.isAdmin()) {
            new AdminDashboardFrame().setVisible(true);
        } else {
            new VoterDashboardFrame(user).setVisible(true);
        }
    }
}
