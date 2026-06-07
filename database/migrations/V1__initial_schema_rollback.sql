-- =====================================================
-- eCommerce Bookstore Database Rollback Script
-- Version: 1.0
-- Description: Rollback script for initial schema
-- =====================================================

-- Drop tables in reverse order of dependencies
DROP TABLE IF EXISTS recommendations CASCADE;
DROP TABLE IF EXISTS payments CASCADE;
DROP TABLE IF EXISTS order_items CASCADE;
DROP TABLE IF EXISTS orders CASCADE;
DROP TABLE IF EXISTS cart_items CASCADE;
DROP TABLE IF EXISTS carts CASCADE;
DROP TABLE IF EXISTS reviews CASCADE;
DROP TABLE IF EXISTS book_authors CASCADE;
DROP TABLE IF EXISTS books CASCADE;
DROP TABLE IF EXISTS categories CASCADE;
DROP TABLE IF EXISTS addresses CASCADE;
DROP TABLE IF EXISTS users CASCADE;

-- Drop triggers
DROP TRIGGER IF EXISTS update_users_updated_at ON users;
DROP TRIGGER IF EXISTS update_books_updated_at ON books;
DROP TRIGGER IF EXISTS update_carts_updated_at ON carts;
DROP TRIGGER IF EXISTS update_orders_updated_at ON orders;

-- Drop functions
DROP FUNCTION IF EXISTS update_updated_at_column();

-- Drop extensions (optional - only if not used by other databases)
-- DROP EXTENSION IF EXISTS "uuid-ossp";

-- =====================================================
-- End of Rollback Script
-- =====================================================

-- Made with Bob
