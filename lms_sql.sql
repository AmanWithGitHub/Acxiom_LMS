CREATE DATABASE lms;
USE lms;


CREATE TABLE login (
    username VARCHAR(100) PRIMARY KEY,
    password VARCHAR(100) NOT NULL
);

INSERT INTO login (username, password)
VALUES ('admin', 'admin123');
INSERT INTO login (username, password)
VALUES ('anshika', 'ans123');

ALTER TABLE issued_books
ADD COLUMN fine_paid VARCHAR(10) DEFAULT 'no';


CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255),
    isbn VARCHAR(100),
    publisher VARCHAR(255)
);

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    phone VARCHAR(50),
    course VARCHAR(100),
    branch VARCHAR(100)
);


CREATE TABLE issued_books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_name VARCHAR(255) NOT NULL,
    roll_number VARCHAR(50) NOT NULL,
    student_name VARCHAR(255) NOT NULL,
    issue_date DATE NOT NULL,
    return_date DATE
);





