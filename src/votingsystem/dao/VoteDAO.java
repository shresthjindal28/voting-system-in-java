package votingsystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import votingsystem.db.DatabaseConnection;

public class VoteDAO {
    // Records a user's vote safely inside one database transaction.
    public boolean castVote(int userId, int candidateId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                if (hasUserAlreadyVoted(connection, userId)) {
                    connection.rollback();
                    return false;
                }
                insertVote(connection, userId, candidateId);
                incrementCandidateVote(connection, candidateId);
                markUserAsVoted(connection, userId);
                connection.commit();
                return true;
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    // Checks whether a voter has already submitted a vote.
    private boolean hasUserAlreadyVoted(Connection connection, int userId) throws SQLException {
        String sql = "SELECT has_voted FROM users WHERE id = ? FOR UPDATE";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() && resultSet.getBoolean("has_voted");
            }
        }
    }

    // Inserts the selected vote record.
    private void insertVote(Connection connection, int userId, int candidateId) throws SQLException {
        String sql = "INSERT INTO votes (user_id, candidate_id) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, candidateId);
            statement.executeUpdate();
        }
    }

    // Adds one vote to the selected candidate.
    private void incrementCandidateVote(Connection connection, int candidateId) throws SQLException {
        String sql = "UPDATE candidates SET vote_count = vote_count + 1 WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, candidateId);
            statement.executeUpdate();
        }
    }

    // Marks the voter as finished so they cannot vote again.
    private void markUserAsVoted(Connection connection, int userId) throws SQLException {
        String sql = "UPDATE users SET has_voted = TRUE WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.executeUpdate();
        }
    }
}
