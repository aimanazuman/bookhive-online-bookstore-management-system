-- ============================================================
-- BookHive: Online Bookstore Management System
-- Database Schema for MySQL 8
-- ============================================================

DROP DATABASE IF EXISTS bookhive;
CREATE DATABASE bookhive DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bookhive;

-- ============================================================
-- 1. USERS TABLE (Login & Role Management)
-- ============================================================
CREATE TABLE users (
    user_id     INT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,          -- BCrypt hashed
    full_name   VARCHAR(100) NOT NULL,
    email       VARCHAR(100) NOT NULL UNIQUE,
    role        ENUM('ADMIN', 'CUSTOMER') NOT NULL DEFAULT 'CUSTOMER',
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- 2. CATEGORIES TABLE
-- ============================================================
CREATE TABLE categories (
    category_id   INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE,
    description   TEXT
) ENGINE=InnoDB;

-- ============================================================
-- 3. BOOKS TABLE
-- ============================================================
CREATE TABLE books (
    book_id       INT AUTO_INCREMENT PRIMARY KEY,
    title         VARCHAR(255) NOT NULL,
    author        VARCHAR(150) NOT NULL,
    isbn          VARCHAR(20)  UNIQUE,
    price         DECIMAL(10,2) NOT NULL,
    stock_qty     INT NOT NULL DEFAULT 0,
    category_id   INT,
    description   TEXT,
    image_url     VARCHAR(255),
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
        ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- 4. ORDERS TABLE
-- ============================================================
CREATE TABLE orders (
    order_id      INT AUTO_INCREMENT PRIMARY KEY,
    user_id       INT NOT NULL,
    order_date    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount  DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    status        ENUM('PENDING', 'CONFIRMED', 'SHIPPED', 'DELIVERED', 'CANCELLED')
                  NOT NULL DEFAULT 'PENDING',
    shipping_address TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- 5. ORDER_ITEMS TABLE (Bridge / Junction Table)
-- ============================================================
CREATE TABLE order_items (
    item_id       INT AUTO_INCREMENT PRIMARY KEY,
    order_id      INT NOT NULL,
    book_id       INT NOT NULL,
    quantity      INT NOT NULL DEFAULT 1,
    unit_price    DECIMAL(10,2) NOT NULL,
    subtotal      DECIMAL(10,2) GENERATED ALWAYS AS (quantity * unit_price) STORED,
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books(book_id)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- INDEXES for Search Performance
-- ============================================================
CREATE INDEX idx_books_title  ON books(title);
CREATE INDEX idx_books_author ON books(author);
CREATE INDEX idx_books_isbn   ON books(isbn);
CREATE INDEX idx_orders_user  ON orders(user_id);

-- ============================================================
-- SAMPLE DATA
-- ============================================================

-- Default Admin (password: admin123 — BCrypt hashed)
INSERT INTO users (username, password, full_name, email, role) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'System Administrator', 'admin@bookhive.com', 'ADMIN');

-- Sample Customer (password: customer123)
INSERT INTO users (username, password, full_name, email, role) VALUES
('johndoe', '$2a$10$HfzIhGCCaxqyaIdGgjARSuOKAcm1Uy82YfLuNaajn6JrjLWy9Sj/W', 'John Doe', 'john@example.com', 'CUSTOMER');

-- Categories
INSERT INTO categories (category_name, description) VALUES
('Fiction',         'Novels, short stories, and literary fiction'),
('Non-Fiction',     'Biographies, history, science, and educational books'),
('Technology',      'Programming, IT, software engineering, and computer science'),
('Business',        'Management, finance, marketing, and entrepreneurship'),
('Children',        'Picture books, early readers, and young adult fiction');

-- Books
INSERT INTO books (title, author, isbn, price, stock_qty, category_id, description) VALUES
('The Great Gatsby',          'F. Scott Fitzgerald', '978-0743273565', 45.90, 25, 1, 'A classic novel set in the Jazz Age about the mysterious Jay Gatsby.'),
('Clean Code',                'Robert C. Martin',    '978-0132350884', 129.90, 15, 3, 'A handbook of agile software craftsmanship for writing clean, maintainable code.'),
('Atomic Habits',             'James Clear',         '978-0735211292', 69.90, 40, 4, 'An easy and proven way to build good habits and break bad ones.'),
('Harry Potter and the Philosopher''s Stone', 'J.K. Rowling', '978-0747532699', 55.90, 50, 1, 'The first book in the beloved Harry Potter series.'),
('Sapiens',                   'Yuval Noah Harari',   '978-0062316097', 75.90, 30, 2, 'A brief history of humankind from the Stone Age to the present.'),
('Introduction to Algorithms','Thomas H. Cormen',    '978-0262033848', 189.90, 10, 3, 'The comprehensive textbook on algorithms, widely used in universities.'),
('Rich Dad Poor Dad',         'Robert T. Kiyosaki',  '978-1612680194', 49.90, 35, 4, 'What the rich teach their kids about money that the poor and middle class do not.'),
('The Very Hungry Caterpillar','Eric Carle',          '978-0399226908', 29.90, 60, 5, 'A beloved children''s picture book about a caterpillar''s journey to becoming a butterfly.'),
('Thinking, Fast and Slow',   'Daniel Kahneman',     '978-0374533557', 65.90, 20, 2, 'Nobel laureate explores the two systems that drive the way we think.'),
('The Pragmatic Programmer',  'David Thomas',        '978-0135957059', 159.90, 12, 3, 'A timeless guide to software development and programming best practices.');

-- Sample Order
INSERT INTO orders (user_id, total_amount, status, shipping_address) VALUES
(2, 175.80, 'CONFIRMED', '123 Main Street, Petaling Jaya, Selangor');

INSERT INTO order_items (order_id, book_id, quantity, unit_price) VALUES
(1, 1, 1, 45.90),
(1, 3, 1, 69.90),
(1, 8, 2, 29.90);
