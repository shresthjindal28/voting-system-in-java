package votingsystem.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import votingsystem.dao.CandidateDAO;
import votingsystem.model.Candidate;

public class AdminDashboardFrame extends JFrame {
    private final CandidateDAO candidateDAO = new CandidateDAO();
    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Party", "Votes"}, 0);
    private final JTable candidateTable = new JTable(tableModel);
    private final JTextField nameField = new JTextField(14);
    private final JTextField partyField = new JTextField(14);

    // Builds the admin dashboard window.
    public AdminDashboardFrame() {
        setTitle("Voting System - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 430);
        setLocationRelativeTo(null);
        add(createHeader(), BorderLayout.NORTH);
        add(new JScrollPane(candidateTable), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
        refreshCandidates();
    }

    // Creates the top title and logout controls.
    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Admin Dashboard", JLabel.CENTER), BorderLayout.CENTER);
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(event -> logout());
        panel.add(logoutButton, BorderLayout.EAST);
        return panel;
    }

    // Creates the form and action buttons at the bottom.
    private JPanel createBottomPanel() {
        JPanel wrapper = new JPanel(new GridLayout(2, 1));
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Party:"));
        formPanel.add(partyField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton addButton = new JButton("Add Candidate");
        JButton deleteButton = new JButton("Delete Selected");
        JButton refreshButton = new JButton("Refresh Results");
        addButton.addActionListener(event -> addCandidate());
        deleteButton.addActionListener(event -> deleteSelectedCandidate());
        refreshButton.addActionListener(event -> refreshCandidates());
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        wrapper.add(formPanel);
        wrapper.add(buttonPanel);
        return wrapper;
    }

    // Loads candidates and vote counts into the table.
    private void refreshCandidates() {
        try {
            tableModel.setRowCount(0);
            List<Candidate> candidates = candidateDAO.getAllCandidates();
            for (Candidate candidate : candidates) {
                tableModel.addRow(new Object[]{
                        candidate.getId(),
                        candidate.getName(),
                        candidate.getParty(),
                        candidate.getVoteCount()
                });
            }
        } catch (SQLException exception) {
            SwingUtils.showError(this, "Could not load candidates: " + exception.getMessage());
        }
    }

    // Adds a candidate after validating the form fields.
    private void addCandidate() {
        String name = nameField.getText().trim();
        String party = partyField.getText().trim();
        if (name.isBlank() || party.isBlank()) {
            SwingUtils.showError(this, "Please enter candidate name and party.");
            return;
        }
        try {
            candidateDAO.addCandidate(name, party);
            nameField.setText("");
            partyField.setText("");
            refreshCandidates();
            SwingUtils.showInfo(this, "Candidate added successfully.");
        } catch (SQLException exception) {
            SwingUtils.showError(this, "Could not add candidate: " + exception.getMessage());
        }
    }

    // Deletes the selected candidate when it has no votes.
    private void deleteSelectedCandidate() {
        int selectedRow = candidateTable.getSelectedRow();
        if (selectedRow < 0) {
            SwingUtils.showError(this, "Please select a candidate to delete.");
            return;
        }
        int candidateId = (int) tableModel.getValueAt(selectedRow, 0);
        if (!SwingUtils.confirm(this, "Delete selected candidate? Candidates with votes cannot be deleted.")) {
            return;
        }
        try {
            boolean deleted = candidateDAO.deleteCandidate(candidateId);
            refreshCandidates();
            if (deleted) {
                SwingUtils.showInfo(this, "Candidate deleted successfully.");
            } else {
                SwingUtils.showError(this, "Candidate was not deleted because votes already exist.");
            }
        } catch (SQLException exception) {
            SwingUtils.showError(this, "Could not delete candidate: " + exception.getMessage());
        }
    }

    // Closes the dashboard and returns to the login window.
    private void logout() {
        dispose();
        new LoginFrame().setVisible(true);
    }
}
