CREATE DATABASE IF NOT EXISTS voting_system;

USE voting_system;

DROP TABLE IF EXISTS votes;
DROP TABLE IF EXISTS candidates;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role ENUM('ADMIN', 'VOTER') NOT NULL,
    has_voted BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE candidates (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    party VARCHAR(100) NOT NULL,
    vote_count INT NOT NULL DEFAULT 0
);

CREATE TABLE votes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL UNIQUE,
    candidate_id INT NOT NULL,
    voted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_votes_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_votes_candidate FOREIGN KEY (candidate_id) REFERENCES candidates(id) ON DELETE CASCADE
);

INSERT INTO users (username, password, full_name, role, has_voted) VALUES
('admin', 'admin123', 'System Admin', 'ADMIN', FALSE),
('voter1', 'voter123', 'First Voter', 'VOTER', FALSE),
('voter2', 'voter123', 'Second Voter', 'VOTER', FALSE);

INSERT INTO candidates (name, party, vote_count) VALUES
('Aarav Sharma', 'Progress Party', 0),
('Meera Kapoor', 'People First', 0),
('Rohan Verma', 'Unity Front', 0);
