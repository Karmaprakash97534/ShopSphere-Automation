-- Example schema/data for a LOCAL test database only. Never run against production.
CREATE DATABASE IF NOT EXISTS shopsphere_test;
USE shopsphere_test;
CREATE TABLE IF NOT EXISTS test_users (id INT PRIMARY KEY AUTO_INCREMENT, email VARCHAR(255) NOT NULL UNIQUE, status VARCHAR(20) NOT NULL);
INSERT INTO test_users(email,status) VALUES ('qa.demo@example.test','ACTIVE') ON DUPLICATE KEY UPDATE status='ACTIVE';
SELECT id,email,status FROM test_users WHERE email='qa.demo@example.test';
