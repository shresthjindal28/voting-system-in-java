package votingsystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import votingsystem.db.DatabaseConnection;
import votingsystem.model.User;

public class UserDAO {
    // Authenticates a user by username and password.
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, full_name, role, has_voted FROM users WHERE username = ? AND password = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, password);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapUser(resultSet);
                }
            }
        }
        return null;
    }

    // Converts the current result row into a User object.
    private User mapUser(ResultSet resultSet) throws SQLException {
        return new User(
                resultSet.getInt("id"),
                resultSet.getString("username"),
                resultSet.getString("full_name"),
                resultSet.getString("role"),
                resultSet.getBoolean("has_voted")
        );
    }
}
