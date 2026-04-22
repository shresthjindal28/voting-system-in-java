package votingsystem.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import votingsystem.dao.CandidateDAO;
import votingsystem.dao.VoteDAO;
import votingsystem.model.Candidate;
import votingsystem.model.User;

public class VoterDashboardFrame extends JFrame {
    private final User user;
    private final CandidateDAO candidateDAO = new CandidateDAO();
    private final VoteDAO voteDAO = new VoteDAO();
    private final ButtonGroup candidateGroup = new ButtonGroup();
    private final JPanel candidatePanel = new JPanel(new GridLayout(0, 1, 8, 8));
    private final Map<JRadioButton, Candidate> candidateByButton = new HashMap<>();

    // Builds the voter dashboard window for one logged-in user.
    public VoterDashboardFrame(User user) {
        this.user = user;
        setTitle("Voting System - Voter Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 380);
        setLocationRelativeTo(null);
        add(createHeader(), BorderLayout.NORTH);
        add(new JScrollPane(candidatePanel), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
        loadCandidates();
    }

    // Creates the top user greeting and logout button.
    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Welcome, " + user.getFullName(), JLabel.CENTER), BorderLayout.CENTER);
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(event -> logout());
        panel.add(logoutButton, BorderLayout.EAST);
        return panel;
    }

    // Creates the vote button area at the bottom.
    private JPanel createFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton voteButton = new JButton("Cast Vote");
        voteButton.addActionListener(event -> castVote());
        voteButton.setEnabled(!user.hasVoted());
        panel.add(voteButton);
        if (user.hasVoted()) {
            panel.add(new JLabel("You have already voted."));
        }
        return panel;
    }

    // Loads candidates into radio buttons for voting.
    private void loadCandidates() {
        candidatePanel.removeAll();
        candidateByButton.clear();
        try {
            List<Candidate> candidates = candidateDAO.getAllCandidates();
            if (candidates.isEmpty()) {
                candidatePanel.add(new JLabel("No candidates are available yet.", JLabel.CENTER));
            }
            for (Candidate candidate : candidates) {
                addCandidateOption(candidate);
            }
            candidatePanel.revalidate();
            candidatePanel.repaint();
        } catch (SQLException exception) {
            SwingUtils.showError(this, "Could not load candidates: " + exception.getMessage());
        }
    }

    // Adds one candidate radio button to the ballot.
    private void addCandidateOption(Candidate candidate) {
        JRadioButton radioButton = new JRadioButton(candidate.toString());
        radioButton.setEnabled(!user.hasVoted());
        candidateGroup.add(radioButton);
        candidateByButton.put(radioButton, candidate);
        candidatePanel.add(radioButton);
    }

    // Submits the selected vote after confirmation.
    private void castVote() {
        Candidate selectedCandidate = getSelectedCandidate();
        if (selectedCandidate == null) {
            SwingUtils.showError(this, "Please select a candidate.");
            return;
        }
        if (!SwingUtils.confirm(this, "Cast your vote for " + selectedCandidate.getName() + "?")) {
            return;
        }
        try {
            boolean voted = voteDAO.castVote(user.getId(), selectedCandidate.getId());
            if (voted) {
                SwingUtils.showInfo(this, "Your vote has been recorded.");
                dispose();
                new LoginFrame().setVisible(true);
            } else {
                SwingUtils.showError(this, "You have already voted.");
            }
        } catch (SQLException exception) {
            SwingUtils.showError(this, "Could not cast vote: " + exception.getMessage());
        }
    }

    // Finds the candidate linked to the selected radio button.
    private Candidate getSelectedCandidate() {
        for (Map.Entry<JRadioButton, Candidate> entry : candidateByButton.entrySet()) {
            if (entry.getKey().isSelected()) {
                return entry.getValue();
            }
        }
        return null;
    }

    // Closes the dashboard and returns to the login window.
    private void logout() {
        dispose();
        new LoginFrame().setVisible(true);
    }
}
