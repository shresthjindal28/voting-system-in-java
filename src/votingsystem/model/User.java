package votingsystem.model;

public class User {
    private final int id;
    private final String username;
    private final String fullName;
    private final String role;
    private final boolean hasVoted;

    // Stores user details loaded from the database.
    public User(int id, String username, String fullName, String role, boolean hasVoted) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.role = role;
        this.hasVoted = hasVoted;
    }

    // Returns the user id.
    public int getId() {
        return id;
    }

    // Returns the unique username.
    public String getUsername() {
        return username;
    }

    // Returns the display name of the user.
    public String getFullName() {
        return fullName;
    }

    // Returns the role assigned to the user.
    public String getRole() {
        return role;
    }

    // Returns whether the voter has already voted.
    public boolean hasVoted() {
        return hasVoted;
    }

    // Checks whether this user is an admin.
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
}
