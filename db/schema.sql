-- schema.sql: SQLite Schema Definition

CREATE TABLE IF NOT EXISTS students (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    age INTEGER NOT NULL,
    course TEXT NOT NULL,
    gpa REAL NOT NULL
);

-- Seed data
INSERT OR IGNORE INTO students (id, name, email, age, course, gpa) VALUES
(1, 'John Doe', 'john.doe@edu.com', 20, 'Java Programming', 3.85),
(2, 'Amit Patel', 'amit.p@edu.com', 21, 'SQL & DBMS Schema Design', 3.92),
(3, 'Jessica Brown', 'jessica.b@edu.com', 22, 'Java Programming', 3.45),
(4, 'Rahul Sharma', 'rahul.s@edu.com', 19, 'Java Programming', 3.70),
(5, 'Emma Watson', 'emma.w@edu.com', 23, 'SQL Query Optimization', 3.10);
