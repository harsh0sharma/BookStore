-- ============================================
-- Dummy Data Insertion Script for Bookstore
-- ============================================
-- This script inserts sample data for testing
-- Run after the schema is created
-- ============================================

-- Clear existing data (optional - uncomment if needed)
-- TRUNCATE TABLE order_items, orders, cart_items, carts, reviews, recommendations, addresses, payments, books, categories, users CASCADE;

-- ============================================
-- 1. USERS
-- ============================================
-- Password for all users: "password123"
-- BCrypt hash: $2a$10$YKFJ3/yDOdHhzjeTF/9CmeeiENWTJpgL1oUWcWPvHAGrQhO9wOfe.

INSERT INTO users (id, email, password_hash, first_name, last_name, phone, role, is_active, email_verified, created_at, updated_at) VALUES
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 'admin@bookstore.com', '$2a$10$YKFJ3/yDOdHhzjeTF/9CmeeiENWTJpgL1oUWcWPvHAGrQhO9wOfe.', 'Admin', 'User', '+1234567890', 'ADMIN', true, true, NOW(), NOW()),
('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'john.doe@example.com', '$2a$10$YKFJ3/yDOdHhzjeTF/9CmeeiENWTJpgL1oUWcWPvHAGrQhO9wOfe.', 'John', 'Doe', '+1234567891', 'CUSTOMER', true, true, NOW(), NOW()),
('c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 'jane.smith@example.com', '$2a$10$YKFJ3/yDOdHhzjeTF/9CmeeiENWTJpgL1oUWcWPvHAGrQhO9wOfe.', 'Jane', 'Smith', '+1234567892', 'CUSTOMER', true, true, NOW(), NOW()),
('d3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 'bob.wilson@example.com', '$2a$10$YKFJ3/yDOdHhzjeTF/9CmeeiENWTJpgL1oUWcWPvHAGrQhO9wOfe.', 'Bob', 'Wilson', '+1234567893', 'CUSTOMER', true, true, NOW(), NOW()),
('e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', 'alice.brown@example.com', '$2a$10$YKFJ3/yDOdHhzjeTF/9CmeeiENWTJpgL1oUWcWPvHAGrQhO9wOfe.', 'Alice', 'Brown', '+1234567894', 'CUSTOMER', true, true, NOW(), NOW())
ON CONFLICT (email) DO NOTHING;

-- ============================================
-- 2. CATEGORIES
-- ============================================

INSERT INTO categories (id, name, slug, description, parent_id, is_active, display_order, created_at, updated_at) VALUES
('10000000-0000-0000-0000-000000000001', 'Fiction', 'fiction', 'Fictional literature and novels', NULL, true, 1, NOW(), NOW()),
('10000000-0000-0000-0000-000000000002', 'Non-Fiction', 'non-fiction', 'Non-fictional books and educational content', NULL, true, 2, NOW(), NOW()),
('10000000-0000-0000-0000-000000000003', 'Science Fiction', 'science-fiction', 'Science fiction novels and stories', '10000000-0000-0000-0000-000000000001', true, 1, NOW(), NOW()),
('10000000-0000-0000-0000-000000000004', 'Mystery', 'mystery', 'Mystery and thriller novels', '10000000-0000-0000-0000-000000000001', true, 2, NOW(), NOW()),
('10000000-0000-0000-0000-000000000005', 'Romance', 'romance', 'Romance novels', '10000000-0000-0000-0000-000000000001', true, 3, NOW(), NOW()),
('10000000-0000-0000-0000-000000000006', 'Biography', 'biography', 'Biographies and memoirs', '10000000-0000-0000-0000-000000000002', true, 1, NOW(), NOW()),
('10000000-0000-0000-0000-000000000007', 'Self-Help', 'self-help', 'Self-improvement and personal development', '10000000-0000-0000-0000-000000000002', true, 2, NOW(), NOW()),
('10000000-0000-0000-0000-000000000008', 'Technology', 'technology', 'Technology and programming books', '10000000-0000-0000-0000-000000000002', true, 3, NOW(), NOW())
ON CONFLICT (slug) DO NOTHING;

-- ============================================
-- 3. BOOKS
-- ============================================

INSERT INTO books (id, title, slug, author, isbn, description, price, stock_quantity, category_id, publisher, publication_date, pages, language, format, cover_image_url, is_active, is_featured, created_at, updated_at) VALUES
-- Science Fiction
('20000000-0000-0000-0000-000000000001', 'Dune', 'dune', 'Frank Herbert', '978-0441172719', 'Set on the desert planet Arrakis, Dune is the story of the boy Paul Atreides, heir to a noble family tasked with ruling an inhospitable world.', 24.99, 50, '10000000-0000-0000-0000-000000000003', 'Ace Books', '1965-08-01', 688, 'English', 'PAPERBACK', 'https://images.example.com/dune.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000002', 'The Martian', 'the-martian', 'Andy Weir', '978-0553418026', 'Six days ago, astronaut Mark Watney became one of the first people to walk on Mars. Now, he''s sure he''ll be the first person to die there.', 19.99, 75, '10000000-0000-0000-0000-000000000003', 'Crown Publishing', '2014-02-11', 369, 'English', 'PAPERBACK', 'https://images.example.com/martian.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000003', 'Foundation', 'foundation', 'Isaac Asimov', '978-0553293357', 'For twelve thousand years the Galactic Empire has ruled supreme. Now it is dying.', 18.99, 60, '10000000-0000-0000-0000-000000000003', 'Spectra', '1951-06-01', 296, 'English', 'PAPERBACK', 'https://images.example.com/foundation.jpg', true, false, NOW(), NOW()),

-- Mystery
('20000000-0000-0000-0000-000000000004', 'The Girl with the Dragon Tattoo', 'girl-dragon-tattoo', 'Stieg Larsson', '978-0307454546', 'Harriet Vanger, a scion of one of Sweden''s wealthiest families disappeared over forty years ago.', 22.99, 45, '10000000-0000-0000-0000-000000000004', 'Vintage Crime', '2005-08-01', 590, 'English', 'PAPERBACK', 'https://images.example.com/dragon-tattoo.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000005', 'Gone Girl', 'gone-girl', 'Gillian Flynn', '978-0307588371', 'On a warm summer morning in North Carthage, Missouri, it is Nick and Amy Dunne''s fifth wedding anniversary.', 21.99, 55, '10000000-0000-0000-0000-000000000004', 'Crown Publishing', '2012-06-05', 432, 'English', 'HARDCOVER', 'https://images.example.com/gone-girl.jpg', true, false, NOW(), NOW()),

-- Romance
('20000000-0000-0000-0000-000000000006', 'Pride and Prejudice', 'pride-prejudice', 'Jane Austen', '978-0141439518', 'When Elizabeth Bennet meets Mr. Darcy she is repelled by his overbearing pride.', 15.99, 100, '10000000-0000-0000-0000-000000000005', 'Penguin Classics', '1813-01-28', 432, 'English', 'PAPERBACK', 'https://images.example.com/pride-prejudice.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000007', 'The Notebook', 'the-notebook', 'Nicholas Sparks', '978-0446676090', 'Every so often a love story so captures our hearts that it becomes more than a story-it becomes an experience.', 17.99, 80, '10000000-0000-0000-0000-000000000005', 'Grand Central Publishing', '1996-10-01', 214, 'English', 'PAPERBACK', 'https://images.example.com/notebook.jpg', true, false, NOW(), NOW()),

-- Biography
('20000000-0000-0000-0000-000000000008', 'Steve Jobs', 'steve-jobs', 'Walter Isaacson', '978-1451648539', 'Based on more than forty interviews with Steve Jobs conducted over two years.', 29.99, 40, '10000000-0000-0000-0000-000000000006', 'Simon & Schuster', '2011-10-24', 656, 'English', 'HARDCOVER', 'https://images.example.com/steve-jobs.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000009', 'Becoming', 'becoming', 'Michelle Obama', '978-1524763138', 'In her memoir, a work of deep reflection and mesmerizing storytelling, Michelle Obama invites readers into her world.', 32.99, 65, '10000000-0000-0000-0000-000000000006', 'Crown Publishing', '2018-11-13', 448, 'English', 'HARDCOVER', 'https://images.example.com/becoming.jpg', true, true, NOW(), NOW()),

-- Self-Help
('20000000-0000-0000-0000-000000000010', 'Atomic Habits', 'atomic-habits', 'James Clear', '978-0735211292', 'No matter your goals, Atomic Habits offers a proven framework for improving--every day.', 26.99, 90, '10000000-0000-0000-0000-000000000007', 'Avery', '2018-10-16', 320, 'English', 'HARDCOVER', 'https://images.example.com/atomic-habits.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000011', 'The 7 Habits of Highly Effective People', '7-habits', 'Stephen R. Covey', '978-1982137274', 'One of the most inspiring and impactful books ever written.', 24.99, 70, '10000000-0000-0000-0000-000000000007', 'Simon & Schuster', '1989-08-15', 464, 'English', 'PAPERBACK', 'https://images.example.com/7-habits.jpg', true, false, NOW(), NOW()),

-- Technology
('20000000-0000-0000-0000-000000000012', 'Clean Code', 'clean-code', 'Robert C. Martin', '978-0132350884', 'Even bad code can function. But if code isn''t clean, it can bring a development organization to its knees.', 49.99, 35, '10000000-0000-0000-0000-000000000008', 'Prentice Hall', '2008-08-01', 464, 'English', 'PAPERBACK', 'https://images.example.com/clean-code.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000013', 'Design Patterns', 'design-patterns', 'Gang of Four', '978-0201633610', 'Capturing a wealth of experience about the design of object-oriented software.', 54.99, 30, '10000000-0000-0000-0000-000000000008', 'Addison-Wesley', '1994-10-31', 416, 'English', 'HARDCOVER', 'https://images.example.com/design-patterns.jpg', true, false, NOW(), NOW())
ON CONFLICT (isbn) DO NOTHING;

-- ============================================
-- 4. ADDRESSES
-- ============================================

INSERT INTO addresses (id, user_id, address_line1, address_line2, city, state, postal_code, country, is_default, created_at) VALUES
('30000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', '123 Main Street', 'Apt 4B', 'New York', 'NY', '10001', 'USA', true, NOW()),
('30000000-0000-0000-0000-000000000002', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', '456 Oak Avenue', NULL, 'Brooklyn', 'NY', '11201', 'USA', false, NOW()),
('30000000-0000-0000-0000-000000000003', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', '789 Pine Road', 'Suite 200', 'Los Angeles', 'CA', '90001', 'USA', true, NOW()),
('30000000-0000-0000-0000-000000000004', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', '321 Elm Street', NULL, 'Chicago', 'IL', '60601', 'USA', true, NOW()),
('30000000-0000-0000-0000-000000000005', 'e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', '654 Maple Drive', 'Unit 12', 'Seattle', 'WA', '98101', 'USA', true, NOW())
ON CONFLICT DO NOTHING;

-- ============================================
-- 5. CARTS
-- ============================================

INSERT INTO carts (id, user_id, created_at, updated_at) VALUES
('40000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', NOW(), NOW()),
('40000000-0000-0000-0000-000000000002', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', NOW(), NOW()),
('40000000-0000-0000-0000-000000000003', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', NOW(), NOW())
ON CONFLICT DO NOTHING;

-- ============================================
-- 6. CART ITEMS
-- ============================================

INSERT INTO cart_items (id, cart_id, book_id, quantity, added_at) VALUES
('41000000-0000-0000-0000-000000000001', '40000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 2, NOW()),
('41000000-0000-0000-0000-000000000002', '40000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000010', 1, NOW()),
('41000000-0000-0000-0000-000000000003', '40000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000006', 1, NOW()),
('41000000-0000-0000-0000-000000000004', '40000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000012', 1, NOW()),
('41000000-0000-0000-0000-000000000005', '40000000-0000-0000-0000-000000000003', '20000000-0000-0000-0000-000000000004', 1, NOW())
ON CONFLICT DO NOTHING;

-- ============================================
-- 7. ORDERS
-- ============================================

INSERT INTO orders (id, user_id, order_number, status, total_amount, shipping_address_id, billing_address_id, created_at, updated_at) VALUES
('50000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'ORD-2024-001', 'DELIVERED', 74.97, '30000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000001', NOW() - INTERVAL '30 days', NOW() - INTERVAL '25 days'),
('50000000-0000-0000-0000-000000000002', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 'ORD-2024-002', 'SHIPPED', 65.98, '30000000-0000-0000-0000-000000000003', '30000000-0000-0000-0000-000000000003', NOW() - INTERVAL '5 days', NOW() - INTERVAL '3 days'),
('50000000-0000-0000-0000-000000000003', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 'ORD-2024-003', 'PROCESSING', 49.99, '30000000-0000-0000-0000-000000000004', '30000000-0000-0000-0000-000000000004', NOW() - INTERVAL '1 day', NOW() - INTERVAL '1 day'),
('50000000-0000-0000-0000-000000000004', 'e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', 'ORD-2024-004', 'PENDING', 86.97, '30000000-0000-0000-0000-000000000005', '30000000-0000-0000-0000-000000000005', NOW(), NOW())
ON CONFLICT (order_number) DO NOTHING;

-- ============================================
-- 8. ORDER ITEMS
-- ============================================

INSERT INTO order_items (id, order_id, book_id, quantity, price_at_purchase) VALUES
('51000000-0000-0000-0000-000000000001', '50000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 2, 24.99),
('51000000-0000-0000-0000-000000000002', '50000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000002', 1, 19.99),
('51000000-0000-0000-0000-000000000003', '50000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000006', 1, 15.99),
('51000000-0000-0000-0000-000000000004', '50000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000012', 1, 49.99),
('51000000-0000-0000-0000-000000000005', '50000000-0000-0000-0000-000000000003', '20000000-0000-0000-0000-000000000012', 1, 49.99),
('51000000-0000-0000-0000-000000000006', '50000000-0000-0000-0000-000000000004', '20000000-0000-0000-0000-000000000010', 2, 26.99),
('51000000-0000-0000-0000-000000000007', '50000000-0000-0000-0000-000000000004', '20000000-0000-0000-0000-000000000009', 1, 32.99)
ON CONFLICT DO NOTHING;

-- ============================================
-- 9. PAYMENTS
-- ============================================

INSERT INTO payments (id, order_id, payment_method, amount, status, transaction_id, created_at) VALUES
('60000000-0000-0000-0000-000000000001', '50000000-0000-0000-0000-000000000001', 'CREDIT_CARD', 74.97, 'COMPLETED', 'TXN-2024-001', NOW() - INTERVAL '30 days'),
('60000000-0000-0000-0000-000000000002', '50000000-0000-0000-0000-000000000002', 'PAYPAL', 65.98, 'COMPLETED', 'TXN-2024-002', NOW() - INTERVAL '5 days'),
('60000000-0000-0000-0000-000000000003', '50000000-0000-0000-0000-000000000003', 'CREDIT_CARD', 49.99, 'PENDING', 'TXN-2024-003', NOW() - INTERVAL '1 day')
ON CONFLICT DO NOTHING;

-- ============================================
-- 10. REVIEWS
-- ============================================

INSERT INTO reviews (id, book_id, user_id, rating, title, comment, is_verified_purchase, created_at, updated_at) VALUES
('70000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 5, 'Masterpiece of Science Fiction', 'Dune is an absolute masterpiece. The world-building is incredible and the story is captivating from start to finish.', true, NOW() - INTERVAL '20 days', NOW() - INTERVAL '20 days'),
('70000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000002', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 5, 'Couldn''t Put It Down', 'The Martian is a thrilling survival story with great humor. Highly recommend!', true, NOW() - INTERVAL '15 days', NOW() - INTERVAL '15 days'),
('70000000-0000-0000-0000-000000000003', '20000000-0000-0000-0000-000000000006', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 5, 'Timeless Classic', 'Pride and Prejudice never gets old. Austen''s wit and social commentary are brilliant.', false, NOW() - INTERVAL '10 days', NOW() - INTERVAL '10 days'),
('70000000-0000-0000-0000-000000000004', '20000000-0000-0000-0000-000000000010', 'e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', 5, 'Life-Changing Book', 'Atomic Habits has completely transformed how I approach my goals. Practical and actionable advice.', true, NOW() - INTERVAL '5 days', NOW() - INTERVAL '5 days'),
('70000000-0000-0000-0000-000000000005', '20000000-0000-0000-0000-000000000012', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 5, 'Must-Read for Developers', 'Clean Code should be required reading for every programmer. Changed how I write code.', true, NOW() - INTERVAL '3 days', NOW() - INTERVAL '3 days'),
('70000000-0000-0000-0000-000000000006', '20000000-0000-0000-0000-000000000004', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 4, 'Gripping Mystery', 'The Girl with the Dragon Tattoo is a page-turner. Complex plot and interesting characters.', false, NOW() - INTERVAL '2 days', NOW() - INTERVAL '2 days'),
('70000000-0000-0000-0000-000000000007', '20000000-0000-0000-0000-000000000008', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 5, 'Inspiring Biography', 'Walter Isaacson does an excellent job capturing Steve Jobs'' life and legacy.', false, NOW() - INTERVAL '1 day', NOW() - INTERVAL '1 day')
ON CONFLICT DO NOTHING;

-- ============================================
-- 11. RECOMMENDATIONS
-- ============================================

INSERT INTO recommendations (id, user_id, book_id, score, reason, created_at) VALUES
('80000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', '20000000-0000-0000-0000-000000000003', 0.95, 'Based on your interest in Science Fiction', NOW()),
('80000000-0000-0000-0000-000000000002', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', '20000000-0000-0000-0000-000000000013', 0.90, 'Customers who bought Clean Code also bought this', NOW()),
('80000000-0000-0000-0000-000000000003', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', '20000000-0000-0000-0000-000000000005', 0.88, 'Based on your interest in Mystery', NOW()),
('80000000-0000-0000-0000-000000000004', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', '20000000-0000-0000-0000-000000000007', 0.85, 'Based on your interest in Romance', NOW()),
('80000000-0000-0000-0000-000000000005', 'e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', '20000000-0000-0000-0000-000000000011', 0.92, 'Customers who bought Atomic Habits also bought this', NOW())
ON CONFLICT DO NOTHING;

-- ============================================
-- Verification Queries
-- ============================================

-- Count records in each table
SELECT 'users' as table_name, COUNT(*) as count FROM users
UNION ALL
SELECT 'categories', COUNT(*) FROM categories
UNION ALL
SELECT 'books', COUNT(*) FROM books
UNION ALL
SELECT 'addresses', COUNT(*) FROM addresses
UNION ALL
SELECT 'carts', COUNT(*) FROM carts
UNION ALL
SELECT 'cart_items', COUNT(*) FROM cart_items
UNION ALL
SELECT 'orders', COUNT(*) FROM orders
UNION ALL
SELECT 'order_items', COUNT(*) FROM order_items
UNION ALL
SELECT 'payments', COUNT(*) FROM payments
UNION ALL
SELECT 'reviews', COUNT(*) FROM reviews
UNION ALL
SELECT 'recommendations', COUNT(*) FROM recommendations;

-- ============================================
-- Summary
-- ============================================
-- Users: 5 (1 admin, 4 customers)
-- Categories: 8 (2 root, 6 subcategories)
-- Books: 13 (across all categories)
-- Addresses: 5 (one per customer)
-- Carts: 3 (active carts with items)
-- Cart Items: 5
-- Orders: 4 (various statuses)
-- Order Items: 7
-- Payments: 3
-- Reviews: 7
-- Recommendations: 5
-- ============================================

-- Made with Bob
