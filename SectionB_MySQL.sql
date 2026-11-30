
-- 1. Create Database
CREATE DATABASE store_db;

-- 2. Select Database
USE store_db;

-- Create Products Table
CREATE TABLE products (
    product_id INT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DOUBLE,
    stock_quantity INT
);

-- 3. Insert Record
INSERT INTO products
VALUES (201, 'Laptop', 'Electronics', 55000, 10);

-- 4. Display Products
SELECT * FROM products
WHERE price > 1000;

-- 5. Update Stock Quantity
UPDATE products
SET stock_quantity = 20
WHERE product_id = 201;

-- Display Updated Record
SELECT * FROM products;
