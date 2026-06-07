-- ============================================
-- Sample Data for eCommerce Bookstore
-- ============================================

-- Insert Categories
INSERT INTO categories (name, slug, description, parent_id, is_active, display_order) VALUES
('Fiction', 'fiction', 'Fictional literature including novels and short stories', NULL, true, 1),
('Non-Fiction', 'non-fiction', 'Factual books including biographies, history, and more', NULL, true, 2),
('Science Fiction', 'science-fiction', 'Science fiction and futuristic novels', 1, true, 1),
('Mystery', 'mystery', 'Mystery and thriller novels', 1, true, 2),
('Romance', 'romance', 'Romantic fiction', 1, true, 3),
('Biography', 'biography', 'Life stories of notable people', 2, true, 1),
('History', 'history', 'Historical accounts and analysis', 2, true, 2),
('Self-Help', 'self-help', 'Personal development and self-improvement', 2, true, 3),
('Technology', 'technology', 'Books about technology and computing', 2, true, 4),
('Business', 'business', 'Business and entrepreneurship', 2, true, 5);

-- Insert Authors
INSERT INTO authors (name, biography, birth_date, nationality) VALUES
('J.K. Rowling', 'British author best known for the Harry Potter series', '1965-07-31', 'British'),
('George Orwell', 'English novelist and essayist, journalist and critic', '1903-06-25', 'British'),
('Agatha Christie', 'English writer known for detective novels', '1890-09-15', 'British'),
('Isaac Asimov', 'American writer and professor of biochemistry', '1920-01-02', 'American'),
('Stephen King', 'American author of horror, supernatural fiction', '1947-09-21', 'American'),
('Malcolm Gladwell', 'Canadian journalist, author, and public speaker', '1963-09-03', 'Canadian'),
('Yuval Noah Harari', 'Israeli public intellectual, historian and professor', '1976-02-24', 'Israeli'),
('Dale Carnegie', 'American writer and lecturer', '1888-11-24', 'American'),
('Robert C. Martin', 'American software engineer and author', '1952-12-05', 'American'),
('Eric Ries', 'American entrepreneur and author', '1978-09-22', 'American');

-- Insert Books
INSERT INTO books (isbn, title, subtitle, description, category_id, publisher, publication_date, language, pages, format, price, discount_percentage, stock_quantity, is_active, is_featured) VALUES
('9780439708180', 'Harry Potter and the Sorcerer''s Stone', NULL, 'The first book in the Harry Potter series', 1, 'Scholastic', '1998-09-01', 'English', 309, 'hardcover', 24.99, 10, 150, true, true),
('9780451524935', '1984', NULL, 'A dystopian social science fiction novel', 3, 'Signet Classic', '1949-06-08', 'English', 328, 'paperback', 15.99, 0, 200, true, true),
('9780062073488', 'Murder on the Orient Express', NULL, 'A detective novel featuring Hercule Poirot', 4, 'William Morrow', '1934-01-01', 'English', 256, 'paperback', 14.99, 5, 120, true, false),
('9780553293357', 'Foundation', NULL, 'First book in the Foundation series', 3, 'Spectra', '1951-06-01', 'English', 255, 'paperback', 16.99, 0, 80, true, true),
('9781501142970', 'The Shining', NULL, 'Horror novel about a haunted hotel', 4, 'Gallery Books', '1977-01-28', 'English', 447, 'paperback', 18.99, 15, 95, true, false),
('9780316346627', 'Outliers', 'The Story of Success', 'Examines the factors that contribute to high levels of success', 8, 'Little, Brown and Company', '2008-11-18', 'English', 309, 'hardcover', 28.99, 0, 110, true, true),
('9780062316097', 'Sapiens', 'A Brief History of Humankind', 'Explores the history of the human species', 7, 'Harper', '2015-02-10', 'English', 443, 'hardcover', 35.00, 20, 75, true, true),
('9780671027032', 'How to Win Friends and Influence People', NULL, 'Self-help book about interpersonal relations', 8, 'Simon & Schuster', '1936-10-01', 'English', 288, 'paperback', 17.99, 0, 200, true, false),
('9780132350884', 'Clean Code', 'A Handbook of Agile Software Craftsmanship', 'Guide to writing clean, maintainable code', 9, 'Prentice Hall', '2008-08-01', 'English', 464, 'hardcover', 49.99, 10, 60, true, true),
('9780307887894', 'The Lean Startup', 'How Today''s Entrepreneurs Use Continuous Innovation', 'Methodology for developing businesses and products', 10, 'Crown Business', '2011-09-13', 'English', 336, 'hardcover', 26.99, 0, 85, true, true);

-- Link Books to Authors
INSERT INTO book_authors (book_id, author_id, author_order) VALUES
((SELECT id FROM books WHERE isbn = '9780439708180'), (SELECT id FROM authors WHERE name = 'J.K. Rowling'), 1),
((SELECT id FROM books WHERE isbn = '9780451524935'), (SELECT id FROM authors WHERE name = 'George Orwell'), 1),
((SELECT id FROM books WHERE isbn = '9780062073488'), (SELECT id FROM authors WHERE name = 'Agatha Christie'), 1),
((SELECT id FROM books WHERE isbn = '9780553293357'), (SELECT id FROM authors WHERE name = 'Isaac Asimov'), 1),
((SELECT id FROM books WHERE isbn = '9781501142970'), (SELECT id FROM authors WHERE name = 'Stephen King'), 1),
((SELECT id FROM books WHERE isbn = '9780316346627'), (SELECT id FROM authors WHERE name = 'Malcolm Gladwell'), 1),
((SELECT id FROM books WHERE isbn = '9780062316097'), (SELECT id FROM authors WHERE name = 'Yuval Noah Harari'), 1),
((SELECT id FROM books WHERE isbn = '9780671027032'), (SELECT id FROM authors WHERE name = 'Dale Carnegie'), 1),
((SELECT id FROM books WHERE isbn = '9780132350884'), (SELECT id FROM authors WHERE name = 'Robert C. Martin'), 1),
((SELECT id FROM books WHERE isbn = '9780307887894'), (SELECT id FROM authors WHERE name = 'Eric Ries'), 1);

-- Insert Sample Users
INSERT INTO users (email, password_hash, first_name, last_name, phone, role, is_active, email_verified) VALUES
('john.doe@example.com', crypt('password123', gen_salt('bf')), 'John', 'Doe', '+1234567890', 'customer', true, true),
('jane.smith@example.com', crypt('password123', gen_salt('bf')), 'Jane', 'Smith', '+1234567891', 'customer', true, true),
('admin@bookstore.com', crypt('admin123', gen_salt('bf')), 'Admin', 'User', '+1234567892', 'admin', true, true);

-- Insert Sample Addresses
INSERT INTO addresses (user_id, address_type, full_name, phone, address_line1, address_line2, city, state, postal_code, country, is_default) VALUES
((SELECT id FROM users WHERE email = 'john.doe@example.com'), 'both', 'John Doe', '+1234567890', '123 Main Street', 'Apt 4B', 'New York', 'NY', '10001', 'USA', true),
((SELECT id FROM users WHERE email = 'jane.smith@example.com'), 'shipping', 'Jane Smith', '+1234567891', '456 Oak Avenue', NULL, 'Los Angeles', 'CA', '90001', 'USA', true),
((SELECT id FROM users WHERE email = 'jane.smith@example.com'), 'billing', 'Jane Smith', '+1234567891', '789 Pine Road', 'Suite 100', 'Los Angeles', 'CA', '90002', 'USA', false);

-- Insert Sample Carts
INSERT INTO cart (user_id) VALUES
((SELECT id FROM users WHERE email = 'john.doe@example.com')),
((SELECT id FROM users WHERE email = 'jane.smith@example.com'));

-- Insert Sample Cart Items
INSERT INTO cart_items (cart_id, book_id, quantity) VALUES
((SELECT id FROM cart WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com')), 
 (SELECT id FROM books WHERE isbn = '9780439708180'), 1),
((SELECT id FROM cart WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com')), 
 (SELECT id FROM books WHERE isbn = '9780132350884'), 2),
((SELECT id FROM cart WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@example.com')), 
 (SELECT id FROM books WHERE isbn = '9780062316097'), 1);

-- Insert Sample Orders
INSERT INTO orders (user_id, shipping_address_id, billing_address_id, status, subtotal, discount_amount, tax_amount, shipping_cost, total_amount, created_at) VALUES
((SELECT id FROM users WHERE email = 'john.doe@example.com'),
 (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com') AND is_default = true),
 (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com') AND is_default = true),
 'delivered', 44.98, 2.50, 3.60, 5.00, 51.08, CURRENT_TIMESTAMP - INTERVAL '30 days'),
((SELECT id FROM users WHERE email = 'jane.smith@example.com'),
 (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@example.com') AND address_type = 'shipping'),
 (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@example.com') AND address_type = 'billing'),
 'processing', 28.99, 0, 2.32, 5.00, 36.31, CURRENT_TIMESTAMP - INTERVAL '2 days');

-- Insert Sample Order Items
INSERT INTO order_items (order_id, book_id, quantity, unit_price, discount_amount, total_price) VALUES
((SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com')),
 (SELECT id FROM books WHERE isbn = '9780451524935'), 1, 15.99, 0, 15.99),
((SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com')),
 (SELECT id FROM books WHERE isbn = '9780062073488'), 2, 14.99, 0.75, 29.23),
((SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@example.com')),
 (SELECT id FROM books WHERE isbn = '9780316346627'), 1, 28.99, 0, 28.99);

-- Insert Sample Payments
INSERT INTO payments (order_id, payment_method, payment_status, amount, transaction_id, paid_at) VALUES
((SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com')),
 'credit_card', 'completed', 51.08, 'TXN-' || LPAD(floor(random() * 1000000)::text, 6, '0'), CURRENT_TIMESTAMP - INTERVAL '30 days'),
((SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@example.com')),
 'paypal', 'completed', 36.31, 'TXN-' || LPAD(floor(random() * 1000000)::text, 6, '0'), CURRENT_TIMESTAMP - INTERVAL '2 days');

-- Insert Sample Reviews
INSERT INTO reviews (book_id, user_id, order_id, rating, title, comment, is_verified_purchase) VALUES
((SELECT id FROM books WHERE isbn = '9780451524935'),
 (SELECT id FROM users WHERE email = 'john.doe@example.com'),
 (SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com')),
 5, 'A Masterpiece', 'This book is a timeless classic that everyone should read. Orwell''s vision is both terrifying and prophetic.', true),
((SELECT id FROM books WHERE isbn = '9780062073488'),
 (SELECT id FROM users WHERE email = 'john.doe@example.com'),
 (SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@example.com')),
 4, 'Great Mystery', 'Agatha Christie never disappoints. The plot twists kept me guessing until the end.', true),
((SELECT id FROM books WHERE isbn = '9780316346627'),
 (SELECT id FROM users WHERE email = 'jane.smith@example.com'),
 (SELECT id FROM orders WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@example.com')),
 5, 'Eye-Opening', 'Gladwell''s insights into success are fascinating and well-researched. Highly recommend!', true);

-- Insert Sample Recommendations
INSERT INTO recommendations (user_id, book_id, recommendation_score, recommendation_reason, based_on_book_id, is_active) VALUES
((SELECT id FROM users WHERE email = 'john.doe@example.com'),
 (SELECT id FROM books WHERE isbn = '9780553293357'), 0.92, 'Based on your interest in Science Fiction', 
 (SELECT id FROM books WHERE isbn = '9780451524935'), true),
((SELECT id FROM users WHERE email = 'john.doe@example.com'),
 (SELECT id FROM books WHERE isbn = '9781501142970'), 0.85, 'Customers who bought Mystery also bought this', 
 (SELECT id FROM books WHERE isbn = '9780062073488'), true),
((SELECT id FROM users WHERE email = 'jane.smith@example.com'),
 (SELECT id FROM books WHERE isbn = '9780062316097'), 0.95, 'Based on your interest in Non-Fiction', 
 (SELECT id FROM books WHERE isbn = '9780316346627'), true),
((SELECT id FROM users WHERE email = 'jane.smith@example.com'),
 (SELECT id FROM books WHERE isbn = '9780671027032'), 0.88, 'Popular in Self-Help category', NULL, true);

-- Update order status timestamps
UPDATE orders 
SET delivered_at = created_at + INTERVAL '7 days'
WHERE status = 'delivered';

-- Display summary
SELECT 'Sample data inserted successfully!' AS message;
SELECT 'Categories: ' || COUNT(*) FROM categories;
SELECT 'Authors: ' || COUNT(*) FROM authors;
SELECT 'Books: ' || COUNT(*) FROM books;
SELECT 'Users: ' || COUNT(*) FROM users;
SELECT 'Orders: ' || COUNT(*) FROM orders;
SELECT 'Reviews: ' || COUNT(*) FROM reviews;

-- Made with Bob
