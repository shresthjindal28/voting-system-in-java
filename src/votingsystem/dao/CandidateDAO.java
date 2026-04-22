package votingsystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import votingsystem.db.DatabaseConnection;
import votingsystem.model.Candidate;

public class CandidateDAO {
    // Loads all candidates ordered by candidate id.
    public List<Candidate> getAllCandidates() throws SQLException {
        List<Candidate> candidates = new ArrayList<>();
        String sql = "SELECT id, name, party, vote_count FROM candidates ORDER BY id";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                candidates.add(mapCandidate(resultSet));
            }
        }
        return candidates;
    }

    // Adds a new candidate to the election.
    public void addCandidate(String name, String party) throws SQLException {
        String sql = "INSERT INTO candidates (name, party, vote_count) VALUES (?, ?, 0)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, party);
            statement.executeUpdate();
        }
    }

    // Deletes a candidate who has no recorded votes.
    public boolean deleteCandidate(int candidateId) throws SQLException {
        String sql = "DELETE FROM candidates WHERE id = ? AND vote_count = 0";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, candidateId);
            return statement.executeUpdate() > 0;
        }
    }

    // Converts the current result row into a Candidate object.
    private Candidate mapCandidate(ResultSet resultSet) throws SQLException {
        return new Candidate(
                resultSet.getInt("id"),
                resultSet.getString("name"),
                resultSet.getString("party"),
                resultSet.getInt("vote_count")
        );
    }
}
