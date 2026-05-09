-- Quiz System — Database Schema
-- Run this script to create the required MySQL database & tables.

CREATE DATABASE IF NOT EXISTS quiz_system;
USE quiz_system;

-- Users table (stores both regular users and admins)
CREATE TABLE IF NOT EXISTS Users (
    user_id    INT            AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50)    NOT NULL UNIQUE,
    password   VARCHAR(64)    NOT NULL,           -- SHA-256 hex hash
    role       VARCHAR(10)    NOT NULL DEFAULT 'USER'  -- 'USER' or 'ADMIN'
);

-- Quiz table
CREATE TABLE IF NOT EXISTS Quiz (
    quiz_id    INT            AUTO_INCREMENT PRIMARY KEY,
    title      VARCHAR(100)   NOT NULL,
    difficulty VARCHAR(20)    NOT NULL             -- 'Easy', 'Medium', or 'Hard'
);

-- Questions table (belongs to a Quiz)
CREATE TABLE IF NOT EXISTS Questions (
    question_id    INT            AUTO_INCREMENT PRIMARY KEY,
    quiz_id        INT            NOT NULL,
    question_text  VARCHAR(500)   NOT NULL,
    option1        VARCHAR(200)   NOT NULL,
    option2        VARCHAR(200)   NOT NULL,
    option3        VARCHAR(200)   NOT NULL,
    option4        VARCHAR(200)   NOT NULL,
    correct_option INT            NOT NULL,        -- 1, 2, 3, or 4
    FOREIGN KEY (quiz_id) REFERENCES Quiz(quiz_id) ON DELETE CASCADE
);

-- Results table (records each quiz attempt)
CREATE TABLE IF NOT EXISTS Results (
    result_id  INT            AUTO_INCREMENT PRIMARY KEY,
    user_id    INT            NOT NULL,
    quiz_id    INT            NOT NULL,
    score      INT            NOT NULL,
    date       TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (quiz_id) REFERENCES Quiz(quiz_id) ON DELETE CASCADE
);

-- Seed: default admin account
-- Password: 'admin' → SHA-256 hash shown below
-- Change this immediately after first login!
INSERT IGNORE INTO Users (username, password, role)
VALUES ('admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', 'ADMIN');
