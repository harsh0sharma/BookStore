# eCommerce Bookstore Backend - Database Design

A comprehensive PostgreSQL database design for an eCommerce bookstore application with advanced features including user authentication, shopping cart, order management, payment processing, and AI-powered recommendations.

## 📋 Table of Contents

- [Features](#features)
- [Database Overview](#database-overview)
- [Quick Start](#quick-start)
- [Database Schema](#database-schema)
- [Entity Relationships](#entity-relationships)
- [Key Features Implementation](#key-features-implementation)
- [Performance Optimization](#performance-optimization)
- [Security Considerations](#security-considerations)
- [API Integration Guidelines](#api-integration-guidelines)
- [Testing](#testing)
- [Maintenance](#maintenance)

## ✨ Features

### Core Features
- ✅ **User Authentication & Authorization** - Secure user registration and login with role-based access
- ✅ **Book Catalog Management** - Comprehensive book information with categories and authors
- ✅ **Category Browsing** - Hierarchical category structure for easy navigation
- ✅ **Shopping Cart** - Persistent cart with quantity management
- ✅ **Order Management** - Complete order lifecycle from creation to delivery
- ✅ **Payment Processing** - Multiple payment methods with transaction tracking
- ✅ **Order History** - Complete purchase history for users
- ✅ **Buy Again** - Quick reorder from previous purchases
- ✅ **Recommendations** - Personalized book suggestions based on order history
- ✅ **Reviews & Ratings** - User reviews with verified purchase badges
- ✅ **Address Management** - Multiple shipping and billing addresses

### Advanced Features
- 🔍 **Full-Text Search** - Fast book search using PostgreSQL GIN indexes
- 📊 **Analytics Ready** - Views and aggregations for business intelligence
- 🔄 **Audit Trail** - Timestamp tracking on all entities
- 🎯 **Inventory Management** - Real-time stock tracking
- 💰 **Dynamic Pricing** - Support for discounts and promotions
- 🌐 **Multi-language Support** - Books in different languages
- 📱 **Scalable Design** - Partitioning strategy for large datasets

## 🗄️ Database Overview

### Technology Stack
- **Database:** PostgreSQL 12+
- **Extensions:** uuid-ossp, pgcrypto
- **Total Tables:** 13
- **Total Views:** 3
- **Total Indexes:** 40+
- **Total Triggers:** 12

### Entity Count
| Entity | Type | Purpose |
|--------|------|---------|
| users | Core | User accounts and authentication |
| categories | Core | Book categorization |
| authors | Core | Author information |
| books | Core | Book catalog |
| book_authors | Junction | Books-Authors relationship |
| addresses | Supporting | Shipping/billing addresses |
| cart | Core | Shopping cart |
| cart_items | Supporting | Cart line items |
| orders | Core | Order management |
| order_items | Supporting | Order line items |
| payments | Core | Payment transactions |
| reviews | Supporting | Book reviews |
| recommendations | Supporting | Personalized suggestions |

## 🚀 Quick Start

### Prerequisites
- PostgreSQL 12 or higher
- psql command-line tool
- Database admin credentials

### Installation

1. **Create Database**
```bash
createdb ecommerce_bookstore
```

2. **Run Schema**
```bash
psql -d ecommerce_bookstore -f database/schema/schema.sql
```

3. **Verify Installation**
```bash
psql -d ecommerce_bookstore -c "\dt"
```

### Sample Data (Optional)

Create a sample data file `database/schema/sample_data.sql` and run:
```bash
psql -d ecommerce_bookstore -f database/schema/sample_data.sql
```

## 📊 Database Schema

### Core Tables

#### Users Table
Stores user account information with authentication details.
```sql
users (
    id UUID PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    role user_role DEFAULT 'customer',
    ...
)
```

#### Books Table
Main catalog with inventory and pricing.
```sql
books (
    id UUID PRIMARY KEY,
    isbn VARCHAR(13) UNIQUE NOT NULL,
    title VARCHAR(500) NOT NULL,
    category_id INTEGER NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INTEGER NOT NULL,
    average_rating DECIMAL(3, 2),
    ...
)
```

#### Orders Table
Order management with status tracking.
```sql
orders (
    id UUID PRIMARY KEY,
    order_number VARCHAR(50) UNIQUE NOT NULL,
    user_id UUID NOT NULL,
    status order_status DEFAULT 'pending',
    total_amount DECIMAL(10, 2) NOT NULL,
    ...
)
```

For complete schema details, see [schema.sql](database/schema/schema.sql)

## 🔗 Entity Relationships

### Key Relationships

```
Users (1) ──── (1) Cart
Users (1) ──── (N) Orders
Users (1) ──── (N) Addresses
Users (1) ──── (N) Reviews
Users (1) ──── (N) Recommendations

Books (N) ──── (1) Categories
Books (N) ──── (N) Authors (via book_authors)
Books (1) ──── (N) Cart_Items
Books (1) ──── (N) Order_Items
Books (1) ──── (N) Reviews

Orders (1) ──── (N) Order_Items
Orders (1) ──── (N) Payments
Orders (N) ──── (1) Addresses (shipping)
Orders (N) ──── (1) Addresses (billing)

Cart (1) ──── (N) Cart_Items
```

For detailed ER diagram, see [ER_DIAGRAM_DESCRIPTION.md](database/diagrams/ER_DIAGRAM_DESCRIPTION.md)

## 🎯 Key Features Implementation

### 1. User Login
**Tables:** `users`
```sql
-- Login query
SELECT id, email, role, is_active
FROM users
WHERE email = $1 AND password_hash = crypt($2, password_hash);
```

### 2. Browse Books
**Tables:** `books`, `categories`, `authors`, `book_authors`
**View:** `books_with_authors`
```sql
-- Browse with filters
SELECT * FROM books_with_authors
WHERE category_slug = $1 AND is_active = true
ORDER BY created_at DESC
LIMIT 20 OFFSET $2;
```

### 3. Add to Cart
**Tables:** `cart`, `cart_items`
```sql
-- Add item to cart
INSERT INTO cart_items (cart_id, book_id, quantity)
VALUES ($1, $2, $3)
ON CONFLICT (cart_id, book_id) 
DO UPDATE SET quantity = cart_items.quantity + EXCLUDED.quantity;
```

### 4. Place Order
**Tables:** `orders`, `order_items`, `cart`, `cart_items`
```sql
-- Create order from cart
BEGIN;
INSERT INTO orders (...) VALUES (...) RETURNING id;
INSERT INTO order_items (order_id, book_id, quantity, unit_price, total_price)
SELECT $1, book_id, quantity, price, quantity * price
FROM cart_items ci
JOIN books b ON ci.book_id = b.id
WHERE ci.cart_id = $2;
DELETE FROM cart_items WHERE cart_id = $2;
COMMIT;
```

### 5. View Order History
**Tables:** `orders`, `order_items`
**View:** `order_summary`
```sql
-- Get user's orders
SELECT * FROM order_summary
WHERE user_id = $1
ORDER BY created_at DESC;
```

### 6. Buy Again
**Tables:** `orders`, `order_items`, `cart_items`
```sql
-- Copy order items to cart
INSERT INTO cart_items (cart_id, book_id, quantity)
SELECT $1, book_id, quantity
FROM order_items
WHERE order_id = $2;
```

### 7. Recommendations
**Tables:** `recommendations`, `orders`, `order_items`
```sql
-- Get personalized recommendations
SELECT b.*, r.recommendation_score, r.recommendation_reason
FROM recommendations r
JOIN books b ON r.book_id = b.id
WHERE r.user_id = $1 AND r.is_active = true
ORDER BY r.recommendation_score DESC
LIMIT 10;
```

## ⚡ Performance Optimization

### Indexing Strategy

#### Primary Indexes
- All primary keys (automatic)
- All foreign keys for join performance

#### Search Indexes
```sql
-- Book search
CREATE INDEX idx_books_title ON books(title);
CREATE INDEX idx_books_title_fts ON books USING GIN(to_tsvector('english', title));

-- User lookup
CREATE INDEX idx_users_email ON users(email);

-- Order queries
CREATE INDEX idx_orders_user_created ON orders(user_id, created_at);
```

#### Composite Indexes
```sql
-- Common query patterns
CREATE INDEX idx_books_category_created ON books(category_id, created_at);
CREATE INDEX idx_orders_user_status ON orders(user_id, status);
```

### Query Optimization

#### Use Views for Complex Queries
```sql
-- Pre-joined data
SELECT * FROM books_with_authors WHERE category_slug = 'fiction';
SELECT * FROM order_summary WHERE user_id = $1;
SELECT * FROM cart_summary WHERE user_id = $1;
```

#### Partitioning for Large Tables
```sql
-- Partition orders by year
CREATE TABLE orders_2024 PARTITION OF orders
FOR VALUES FROM ('2024-01-01') TO ('2025-01-01');
```

### Caching Strategy
- Cache popular books (Redis/Memcached)
- Cache category tree
- Cache user cart
- Cache recent recommendations

## 🔒 Security Considerations

### Password Security
```sql
-- Use pgcrypto for password hashing
INSERT INTO users (email, password_hash, ...)
VALUES ($1, crypt($2, gen_salt('bf')), ...);
```

### SQL Injection Prevention
- Always use parameterized queries
- Never concatenate user input into SQL

### Data Validation
- CHECK constraints on prices, quantities, ratings
- Email format validation
- ISBN format validation

### Access Control
```sql
-- Role-based access
CREATE ROLE bookstore_admin;
CREATE ROLE bookstore_customer;

GRANT SELECT, INSERT, UPDATE ON orders TO bookstore_customer;
GRANT ALL ON ALL TABLES TO bookstore_admin;
```

### Sensitive Data
- Store only password hashes, never plain text
- Use HTTPS for all API communications
- Encrypt payment gateway responses (JSONB)

## 🔌 API Integration Guidelines

### RESTful Endpoints Mapping

```
GET    /api/books              → SELECT FROM books_with_authors
GET    /api/books/:id          → SELECT FROM books WHERE id = $1
GET    /api/categories         → SELECT FROM categories
POST   /api/cart/items         → INSERT INTO cart_items
GET    /api/cart               → SELECT FROM cart_summary
POST   /api/orders             → INSERT INTO orders, order_items
GET    /api/orders             → SELECT FROM order_summary
GET    /api/recommendations    → SELECT FROM recommendations
POST   /api/reviews            → INSERT INTO reviews
```

### Transaction Management

Always use transactions for multi-table operations:
```javascript
// Example: Place Order
BEGIN TRANSACTION
1. Create order record
2. Create order items from cart
3. Update book inventory
4. Clear cart
5. Create payment record
COMMIT TRANSACTION
```

### Error Handling

Map database errors to HTTP status codes:
- Constraint violation → 400 Bad Request
- Foreign key violation → 404 Not Found
- Unique violation → 409 Conflict
- Permission denied → 403 Forbidden

## 🧪 Testing

### Unit Tests
Test individual queries and constraints:
```sql
-- Test: Cannot add negative quantity
INSERT INTO cart_items (cart_id, book_id, quantity)
VALUES ($1, $2, -1); -- Should fail
```

### Integration Tests
Test complete workflows:
1. User registration → Login → Browse → Add to cart → Checkout → Payment

### Performance Tests
- Load test with 10,000+ books
- Concurrent user simulation
- Query performance benchmarks

### Data Integrity Tests
- Foreign key constraints
- Cascade deletes
- Trigger functionality

## 🔧 Maintenance

### Regular Tasks

#### Daily
- Monitor slow queries
- Check disk space
- Review error logs

#### Weekly
- Analyze query performance
- Update statistics: `ANALYZE;`
- Review index usage

#### Monthly
- Vacuum tables: `VACUUM ANALYZE;`
- Archive old orders
- Review and optimize indexes

### Backup Strategy
```bash
# Full backup
pg_dump ecommerce_bookstore > backup_$(date +%Y%m%d).sql

# Restore
psql ecommerce_bookstore < backup_20240101.sql
```

### Monitoring Queries
```sql
-- Slow queries
SELECT query, mean_exec_time, calls
FROM pg_stat_statements
ORDER BY mean_exec_time DESC
LIMIT 10;

-- Table sizes
SELECT schemaname, tablename, 
       pg_size_pretty(pg_total_relation_size(schemaname||'.'||tablename))
FROM pg_tables
WHERE schemaname = 'public'
ORDER BY pg_total_relation_size(schemaname||'.'||tablename) DESC;
```

## 📚 Documentation

- [Database Design](database/docs/DATABASE_DESIGN.md) - Detailed design decisions
- [ER Diagram](database/diagrams/ER_DIAGRAM_DESCRIPTION.md) - Entity relationships
- [Schema](database/schema/schema.sql) - Complete SQL schema

## 🤝 Contributing

When modifying the schema:
1. Update schema.sql
2. Update ER diagram description
3. Update this README
4. Create migration scripts
5. Test thoroughly

## 📝 License

This database design is provided as-is for educational and commercial use.

## 📧 Support

For questions or issues, please refer to the documentation files in the `database/docs/` directory.

---

**Version:** 1.0.0  
**Last Updated:** 2026-06-07  
**PostgreSQL Version:** 12+