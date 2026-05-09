CREATE DATABASE bookstore_db;

USE bookstore_db;

CREATE TABLE users (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       username VARCHAR(100) UNIQUE,
                       password VARCHAR(255),
                       role VARCHAR(20)
);

CREATE TABLE books (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       title VARCHAR(255),
                       author VARCHAR(255),
                       price DOUBLE,
                       quantity INT,
                       cover_image VARCHAR(255)
);

CREATE TABLE orders (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                        user_id BIGINT,
                        order_date DATETIME,
                        total_amount DOUBLE,
                        status VARCHAR(50)
);

CREATE TABLE order_items (
                             id BIGINT PRIMARY KEY AUTO_INCREMENT,
                             order_id BIGINT,
                             book_id BIGINT,
                             quantity INT,
                             price DOUBLE
);