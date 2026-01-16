-- MySQL init script for AccountDao tests
-- Creates spring_db and tbl_account with some seed data

CREATE DATABASE IF NOT EXISTS spring_db DEFAULT CHARACTER SET utf8mb4;
USE spring_db;

DROP TABLE IF EXISTS tbl_account;
CREATE TABLE tbl_account (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    money DECIMAL(12, 2) NOT NULL DEFAULT 0.00
);



INSERT INTO tbl_account (name, money) VALUES
('Alice', 1200.50),
('Bob', 980.00),
('Charlie', 305.75);
