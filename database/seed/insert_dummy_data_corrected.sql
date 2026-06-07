-- ============================================
-- Corrected Dummy Data Insertion Script
-- Matches actual Hibernate-generated schema
-- ============================================

-- ============================================
-- 1. CATEGORIES (bigint id, no created_at/updated_at)
-- ============================================

INSERT INTO categories (name, slug, description, parent_id, is_active, display_order) VALUES
('Fiction', 'fiction', 'Fictional literature and novels', NULL, true, 1),
('Non-Fiction', 'non-fiction', 'Non-fictional books and educational content', NULL, true, 2),
('Science Fiction', 'science-fiction', 'Science fiction novels and stories', 1, true, 1),
('Mystery', 'mystery', 'Mystery and thriller novels', 1, true, 2),
('Romance', 'romance', 'Romance novels', 1, true, 3),
('Biography', 'biography', 'Biographies and memoirs', 2, true, 1),
('Self-Help', 'self-help', 'Self-improvement and personal development', 2, true, 2),
('Technology', 'technology', 'Technology and programming books', 2, true, 3)
ON CONFLICT (slug) DO NOTHING;

-- ============================================
-- 2. BOOKS (no slug, no author field - uses book_authors table)
-- ============================================

INSERT INTO books (id, title, isbn, description, price, stock_quantity, category_id, publisher, publication_date, pages, language, format, cover_image_url, is_active, is_featured, created_at, updated_at) VALUES
-- Science Fiction
('20000000-0000-0000-0000-000000000001', 'Dune', '978-0441172719', 'Set on the desert planet Arrakis, Dune is the story of the boy Paul Atreides.', 24.99, 50, 3, 'Ace Books', '1965-08-01', 688, 'English', 'PAPERBACK', 'https://images.example.com/dune.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000002', 'The Martian', '978-0553418026', 'Six days ago, astronaut Mark Watney became one of the first people to walk on Mars.', 19.99, 75, 3, 'Crown Publishing', '2014-02-11', 369, 'English', 'PAPERBACK', 'https://images.example.com/martian.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000003', 'Foundation', '978-0553293357', 'For twelve thousand years the Galactic Empire has ruled supreme.', 18.99, 60, 3, 'Spectra', '1951-06-01', 296, 'English', 'PAPERBACK', 'https://images.example.com/foundation.jpg', true, false, NOW(), NOW()),

-- Mystery
('20000000-0000-0000-0000-000000000004', 'The Girl with the Dragon Tattoo', '978-0307454546', 'Harriet Vanger disappeared over forty years ago.', 22.99, 45, 4, 'Vintage Crime', '2005-08-01', 590, 'English', 'PAPERBACK', 'https://images.example.com/dragon-tattoo.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000005', 'Gone Girl', '978-0307588371', 'On a warm summer morning in North Carthage, Missouri.', 21.99, 55, 4, 'Crown Publishing', '2012-06-05', 432, 'English', 'HARDCOVER', 'https://images.example.com/gone-girl.jpg', true, false, NOW(), NOW()),

-- Romance
('20000000-0000-0000-0000-000000000006', 'Pride and Prejudice', '978-0141439518', 'When Elizabeth Bennet meets Mr. Darcy she is repelled by his overbearing pride.', 15.99, 100, 5, 'Penguin Classics', '1813-01-28', 432, 'English', 'PAPERBACK', 'https://images.example.com/pride-prejudice.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000007', 'The Notebook', '978-0446676090', 'Every so often a love story so captures our hearts.', 17.99, 80, 5, 'Grand Central Publishing', '1996-10-01', 214, 'English', 'PAPERBACK', 'https://images.example.com/notebook.jpg', true, false, NOW(), NOW()),

-- Biography
('20000000-0000-0000-0000-000000000008', 'Steve Jobs', '978-1451648539', 'Based on more than forty interviews with Steve Jobs.', 29.99, 40, 6, 'Simon & Schuster', '2011-10-24', 656, 'English', 'HARDCOVER', 'https://images.example.com/steve-jobs.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000009', 'Becoming', '978-1524763138', 'Michelle Obama invites readers into her world.', 32.99, 65, 6, 'Crown Publishing', '2018-11-13', 448, 'English', 'HARDCOVER', 'https://images.example.com/becoming.jpg', true, true, NOW(), NOW()),

-- Self-Help
('20000000-0000-0000-0000-000000000010', 'Atomic Habits', '978-0735211292', 'A proven framework for improving--every day.', 26.99, 90, 7, 'Avery', '2018-10-16', 320, 'English', 'HARDCOVER', 'https://images.example.com/atomic-habits.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000011', 'The 7 Habits of Highly Effective People', '978-1982137274', 'One of the most inspiring and impactful books ever written.', 24.99, 70, 7, 'Simon & Schuster', '1989-08-15', 464, 'English', 'PAPERBACK', 'https://images.example.com/7-habits.jpg', true, false, NOW(), NOW()),

-- Technology
('20000000-0000-0000-0000-000000000012', 'Clean Code', '978-0132350884', 'Even bad code can function. But if code isn''t clean, it can bring a development organization to its knees.', 49.99, 35, 8, 'Prentice Hall', '2008-08-01', 464, 'English', 'PAPERBACK', 'https://images.example.com/clean-code.jpg', true, true, NOW(), NOW()),
('20000000-0000-0000-0000-000000000013', 'Design Patterns', '978-0201633610', 'Capturing a wealth of experience about the design of object-oriented software.', 54.99, 30, 8, 'Addison-Wesley', '1994-10-31', 416, 'English', 'HARDCOVER', 'https://images.example.com/design-patterns.jpg', true, false, NOW(), NOW())
ON CONFLICT (isbn) DO NOTHING;

-- ============================================
-- 3. ADDRESSES (bigint id, has full_name, address_type)
-- ============================================

INSERT INTO addresses (user_id, full_name, address_line1, address_line2, city, state, postal_code, country, phone, address_type, is_default, created_at) VALUES
('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'John Doe', '123 Main Street', 'Apt 4B', 'New York', 'NY', '10001', 'USA', '+1234567891', 'BOTH', true, NOW()),
('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'John Doe', '456 Oak Avenue', NULL, 'Brooklyn', 'NY', '11201', 'USA', '+1234567891', 'SHIPPING', false, NOW()),
('c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 'Jane Smith', '789 Pine Road', 'Suite 200', 'Los Angeles', 'CA', '90001', 'USA', '+1234567892', 'BOTH', true, NOW()),
('d3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 'Bob Wilson', '321 Elm Street', NULL, 'Chicago', 'IL', '60601', 'USA', '+1234567893', 'BOTH', true, NOW()),
('e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', 'Alice Brown', '654 Maple Drive', 'Unit 12', 'Seattle', 'WA', '98101', 'USA', '+1234567894', 'BOTH', true, NOW())
ON CONFLICT DO NOTHING;

-- ============================================
-- 4. CARTS (no created_at, only updated_at)
-- ============================================

INSERT INTO carts (id, user_id, updated_at) VALUES
('40000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', NOW()),
('40000000-0000-0000-0000-000000000002', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', NOW()),
('40000000-0000-0000-0000-000000000003', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', NOW())
ON CONFLICT (user_id) DO NOTHING;

-- ============================================
-- 5. CART ITEMS (bigint id, has unit_price)
-- ============================================

INSERT INTO cart_items (cart_id, book_id, quantity, unit_price, added_at) VALUES
('40000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 2, 24.99, NOW()),
('40000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000010', 1, 26.99, NOW()),
('40000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000006', 1, 15.99, NOW()),
('40000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000012', 1, 49.99, NOW()),
('40000000-0000-0000-0000-000000000003', '20000000-0000-0000-0000-000000000004', 1, 22.99, NOW())
ON CONFLICT DO NOTHING;

-- ============================================
-- 6. ORDERS (bigint address_id, has subtotal, shipping_cost, tax_amount)
-- ============================================

INSERT INTO orders (id, user_id, order_number, status, subtotal, shipping_cost, tax_amount, total_amount, shipping_address_id, billing_address_id, created_at, updated_at) VALUES
('50000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'ORD-2024-001', 'DELIVERED', 69.97, 5.00, 0.00, 74.97, 1, 1, NOW() - INTERVAL '30 days', NOW() - INTERVAL '25 days'),
('50000000-0000-0000-0000-000000000002', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 'ORD-2024-002', 'SHIPPED', 65.98, 0.00, 0.00, 65.98, 3, 3, NOW() - INTERVAL '5 days', NOW() - INTERVAL '3 days'),
('50000000-0000-0000-0000-000000000003', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 'ORD-2024-003', 'PROCESSING', 49.99, 0.00, 0.00, 49.99, 4, 4, NOW() - INTERVAL '1 day', NOW() - INTERVAL '1 day'),
('50000000-0000-0000-0000-000000000004', 'e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', 'ORD-2024-004', 'PENDING', 86.97, 0.00, 0.00, 86.97, 5, 5, NOW(), NOW())
ON CONFLICT (order_number) DO NOTHING;

-- ============================================
-- 7. ORDER ITEMS (bigint id, has unit_price and total_price)
-- ============================================

INSERT INTO order_items (order_id, book_id, quantity, unit_price, total_price) VALUES
('50000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 2, 24.99, 49.98),
('50000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000002', 1, 19.99, 19.99),
('50000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000006', 1, 15.99, 15.99),
('50000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000012', 1, 49.99, 49.99),
('50000000-0000-0000-0000-000000000003', '20000000-0000-0000-0000-000000000012', 1, 49.99, 49.99),
('50000000-0000-0000-0000-000000000004', '20000000-0000-0000-0000-000000000010', 2, 26.99, 53.98),
('50000000-0000-0000-0000-000000000004', '20000000-0000-0000-0000-000000000009', 1, 32.99, 32.99)
ON CONFLICT DO NOTHING;

-- ============================================
-- 8. PAYMENTS (payment_status not status)
-- ============================================

INSERT INTO payments (id, order_id, payment_method, amount, payment_status, transaction_id, created_at) VALUES
('60000000-0000-0000-0000-000000000001', '50000000-0000-0000-0000-000000000001', 'CREDIT_CARD', 74.97, 'COMPLETED', 'TXN-2024-001', NOW() - INTERVAL '30 days'),
('60000000-0000-0000-0000-000000000002', '50000000-0000-0000-0000-000000000002', 'PAYPAL', 65.98, 'COMPLETED', 'TXN-2024-002', NOW() - INTERVAL '5 days'),
('60000000-0000-0000-0000-000000000003', '50000000-0000-0000-0000-000000000003', 'CREDIT_CARD', 49.99, 'PENDING', 'TXN-2024-003', NOW() - INTERVAL '1 day')
ON CONFLICT DO NOTHING;

-- ============================================
-- 9. REVIEWS (bigint id, no updated_at, has helpful_count)
-- ============================================

INSERT INTO reviews (book_id, user_id, rating, title, comment, is_verified_purchase, helpful_count, created_at) VALUES
('20000000-0000-0000-0000-000000000001', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 5, 'Masterpiece of Science Fiction', 'Dune is an absolute masterpiece. The world-building is incredible.', true, 15, NOW() - INTERVAL '20 days'),
('20000000-0000-0000-0000-000000000002', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 5, 'Couldn''t Put It Down', 'The Martian is a thrilling survival story with great humor.', true, 12, NOW() - INTERVAL '15 days'),
('20000000-0000-0000-0000-000000000006', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 5, 'Timeless Classic', 'Pride and Prejudice never gets old. Austen''s wit is brilliant.', false, 8, NOW() - INTERVAL '10 days'),
('20000000-0000-0000-0000-000000000010', 'e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', 5, 'Life-Changing Book', 'Atomic Habits has completely transformed how I approach my goals.', true, 20, NOW() - INTERVAL '5 days'),
('20000000-0000-0000-0000-000000000012', 'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 5, 'Must-Read for Developers', 'Clean Code should be required reading for every programmer.', true, 18, NOW() - INTERVAL '3 days'),
('20000000-0000-0000-0000-000000000004', 'c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 4, 'Gripping Mystery', 'The Girl with the Dragon Tattoo is a page-turner.', false, 10, NOW() - INTERVAL '2 days'),
('20000000-0000-0000-0000-000000000008', 'd3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 5, 'Inspiring Biography', 'Walter Isaacson does an excellent job capturing Steve Jobs'' life.', false, 14, NOW() - INTERVAL '1 day')
ON CONFLICT DO NOTHING;

-- ============================================
-- 10. RECOMMENDATIONS (bigint id, recommendation_score and recommendation_reason)
-- ============================================

INSERT INTO recommendations (user_id, book_id, recommendation_score, recommendation_reason, created_at) VALUES
('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', '20000000-0000-0000-0000-000000000003', 0.95, 'Based on your interest in Science Fiction', NOW()),
('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', '20000000-0000-0000-0000-000000000013', 0.90, 'Customers who bought Clean Code also bought this', NOW()),
('c2eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', '20000000-0000-0000-0000-000000000005', 0.88, 'Based on your interest in Mystery', NOW()),
('d3eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', '20000000-0000-0000-0000-000000000007', 0.85, 'Based on your interest in Romance', NOW()),
('e4eebc99-9c0b-4ef8-bb6d-6bb9bd380a15', '20000000-0000-0000-0000-000000000011', 0.92, 'Customers who bought Atomic Habits also bought this', NOW())
ON CONFLICT DO NOTHING;

-- ============================================
-- Verification
-- ============================================

SELECT 'users' as table_name, COUNT(*) as count FROM users
UNION ALL SELECT 'categories', COUNT(*) FROM categories
UNION ALL SELECT 'books', COUNT(*) FROM books
UNION ALL SELECT 'addresses', COUNT(*) FROM addresses
UNION ALL SELECT 'carts', COUNT(*) FROM carts
UNION ALL SELECT 'cart_items', COUNT(*) FROM cart_items
UNION ALL SELECT 'orders', COUNT(*) FROM orders
UNION ALL SELECT 'order_items', COUNT(*) FROM order_items
UNION ALL SELECT 'payments', COUNT(*) FROM payments
UNION ALL SELECT 'reviews', COUNT(*) FROM reviews
UNION ALL SELECT 'recommendations', COUNT(*) FROM recommendations;

-- Made with Bob
