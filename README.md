# Java Swing Voting System

A simple voting system built with pure Java Swing and a MySQL database.

## Features

- Voter and admin login
- Admin can add, delete, and view candidates
- Voter can vote only once
- Results update from the database
- MySQL transaction used while recording a vote

## Project Structure

```text
database/schema.sql                  MySQL database and sample data
src/votingsystem/App.java            Application entry point
src/votingsystem/db/                 Database connection helper
src/votingsystem/dao/                Database access classes
src/votingsystem/model/              Plain Java model classes
src/votingsystem/ui/                 Swing user interface screens
```

## Setup

1. Create the database and tables:

```bash
mysql -u root -p < database/schema.sql
```

2. Download MySQL Connector/J and keep the jar in a `lib` folder.

Example jar name:

```text
lib/mysql-connector-j-9.2.0.jar
```

3. Update database settings if needed.

The app reads these environment variables first:

```text
DB_URL
DB_USER
DB_PASSWORD
```

Defaults are:

```text
DB_URL=jdbc:mysql://localhost:3306/voting_system
DB_USER=root
DB_PASSWORD=
```

## Compile And Run

```bash
mkdir -p out
javac -cp "lib/mysql-connector-j-9.2.0.jar" -d out $(find src -name "*.java")
java -cp "out:lib/mysql-connector-j-9.2.0.jar" votingsystem.App
```

On Windows, use `;` instead of `:` in the classpath.

## Sample Logins

Admin:

```text
username: admin
password: admin123
```

Voters:

```text
username: voter1
password: voter123

username: voter2
password: voter123
```

## Note

Passwords are stored as plain text only to keep this student project dependency-free. For a real application, store password hashes and add stronger identity checks.
