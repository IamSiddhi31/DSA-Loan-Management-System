CREATE DATABASE IF NOT EXISTS dsa_loan_db;
USE dsa_loan_db;

-- Complete demo schema + sample records. Safe to import before starting Spring Boot.
-- Demo password values are plain text ONLY to keep this learning project easy to run.
-- Never store real passwords this way in a production application.

CREATE TABLE IF NOT EXISTS banks (
 id INT AUTO_INCREMENT PRIMARY KEY, bank_name VARCHAR(150), branch VARCHAR(150),
 contact_number VARCHAR(30), active BOOLEAN DEFAULT TRUE
);
CREATE TABLE IF NOT EXISTS loan_types (
 id INT AUTO_INCREMENT PRIMARY KEY, loan_name VARCHAR(100), min_amount DECIMAL(15,2),
 max_amount DECIMAL(15,2), max_tenure_months INT, description VARCHAR(500), active BOOLEAN DEFAULT TRUE
);
CREATE TABLE IF NOT EXISTS customers (
 id INT AUTO_INCREMENT PRIMARY KEY, full_name VARCHAR(150), email VARCHAR(150) UNIQUE NOT NULL,
 mobile VARCHAR(20), city VARCHAR(100), username VARCHAR(100), password VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS agents (
 id INT AUTO_INCREMENT PRIMARY KEY, full_name VARCHAR(150), email VARCHAR(150) UNIQUE,
 mobile VARCHAR(20), city VARCHAR(100), agent_code VARCHAR(50) UNIQUE, username VARCHAR(100),
 password VARCHAR(255), active BOOLEAN DEFAULT TRUE
);
CREATE TABLE IF NOT EXISTS loan_applications (
 id INT AUTO_INCREMENT PRIMARY KEY, customer_id INT NOT NULL, agent_id INT NULL,
 bank_id INT NOT NULL, loan_type_id INT NOT NULL, requested_amount DECIMAL(15,2),
 tenure_months INT, employment_type VARCHAR(60), monthly_income DECIMAL(15,2),
 status VARCHAR(40), applied_date DATE, admin_remark VARCHAR(500),
 CONSTRAINT fk_loan_customer FOREIGN KEY (customer_id) REFERENCES customers(id),
 CONSTRAINT fk_loan_agent FOREIGN KEY (agent_id) REFERENCES agents(id),
 CONSTRAINT fk_loan_bank FOREIGN KEY (bank_id) REFERENCES banks(id),
 CONSTRAINT fk_loan_type FOREIGN KEY (loan_type_id) REFERENCES loan_types(id)
);

INSERT INTO banks (id, bank_name, branch, contact_number, active) VALUES
(1,'State Bank of India','Pune Camp','020-26050000',1),
(2,'HDFC Bank','Shivajinagar','020-61606161',1),
(3,'ICICI Bank','Kothrud','020-33667777',1),
(4,'Axis Bank','Baner','020-66000000',1);

INSERT INTO loan_types (id, loan_name, min_amount, max_amount, max_tenure_months, description, active) VALUES
(1,'Personal Loan',50000.00,2500000.00,60,'For personal expenses and planned needs',1),
(2,'Home Loan',500000.00,10000000.00,360,'Finance for purchase or construction of a home',1),
(3,'Business Loan',100000.00,5000000.00,84,'Funding for eligible business requirements',1),
(4,'Education Loan',50000.00,4000000.00,180,'Support for higher education expenses',1),
(5,'Vehicle Loan',50000.00,3000000.00,84,'Finance for eligible new or used vehicles',1);

INSERT INTO customers (id, full_name, email, mobile, city, username, password) VALUES
(1,'Aarav Patil','aarav@example.com','9876500001','Pune','aarav','demo123'),
(2,'Neha Kulkarni','neha@example.com','9876500002','Pimpri','neha','demo123'),
(3,'Rohan Deshmukh','rohan@example.com','9876500003','Mumbai','rohan','demo123'),
(4,'Priya Shah','priya@example.com','9876500004','Nashik','priya','demo123');

INSERT INTO agents (id, full_name, email, mobile, city, agent_code, username, password, active) VALUES
(1,'Siddhant More','siddhant.dsa@example.com','9888800001','Pune','DSA-PN-001','siddhant','agent123',1),
(2,'Kavya Joshi','kavya.dsa@example.com','9888800002','Mumbai','DSA-MH-002','kavya','agent123',1);

INSERT INTO loan_applications (id, customer_id, agent_id, bank_id, loan_type_id, requested_amount, tenure_months, employment_type, monthly_income, status, applied_date, admin_remark) VALUES
(1,1,1,1,1,350000.00,36,'Salaried',55000.00,'UNDER_REVIEW','2026-11-20','Income documents under review'),
(2,2,2,2,2,4200000.00,240,'Salaried',95000.00,'APPROVED','2026-11-22','Demo approval status'),
(3,3,1,3,3,800000.00,48,'Business',120000.00,'SUBMITTED','2026-11-25',''),
(4,4,2,4,5,650000.00,60,'Salaried',48000.00,'REJECTED','2026-11-28','Demo rejection status');
