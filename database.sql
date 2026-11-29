CREATE DATABASE employee_department_db;
USE employee_department_db;

CREATE TABLE departments (
    departmentId INT PRIMARY KEY,
    departmentName VARCHAR(100)
);

CREATE TABLE employees (
    employeeId INT PRIMARY KEY,
    employeeName VARCHAR(100),
    role VARCHAR(30),
    salary DOUBLE,
    departmentId INT,
    FOREIGN KEY (departmentId) REFERENCES departments(departmentId)
);

INSERT INTO departments VALUES
(1, 'Development'),
(2, 'Testing'),
(3, 'Management');