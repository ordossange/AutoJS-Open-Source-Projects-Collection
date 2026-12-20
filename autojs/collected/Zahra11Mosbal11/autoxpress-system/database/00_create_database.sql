-- AutoXpress Uganda Limited - step 0: create the database and the application user.
-- Run once as the MySQL root user:   mysql -u root -p < 00_create_database.sql
-- Change the password before you use this anywhere except your own laptop.

CREATE DATABASE IF NOT EXISTS autoxpress CHARACTER SET utf8mb4;

CREATE USER IF NOT EXISTS 'autoxpress'@'localhost' IDENTIFIED BY 'change-me';
GRANT ALL PRIVILEGES ON autoxpress.* TO 'autoxpress'@'localhost';
FLUSH PRIVILEGES;
