# eCommerce Bookstore Database Design

## Overview
This document describes the database design for an eCommerce bookstore application with features including user authentication, book browsing, shopping cart, order management, payment processing, and personalized recommendations.

## 1. Entity List

### Core Entities

1. **users**
   - Stores user account information
   - Handles authentication and profile data

2. **categories**
   - Book categories/genres
   - Hierarchical structure support

3. **books**
   - Book catalog with details
   - Inventory management

4. **authors**
   - Author information
   - Many-to-many relationship with books

5. **book_authors**
   - Junction table for books and authors

6. **cart**
   - Shopping cart for users
   - Temporary storage before checkout

7. **cart_items**
   - Individual items in shopping cart

8. **orders**
   - Order header information
   - Order status tracking

9. **order_items**
   - Line items for each order
   - Captures price at time of purchase

10. **payments**
    - Payment transaction records
    - Payment method and status

11. **addresses**
    - User shipping and billing addresses

12. **reviews**
    - Book reviews and ratings by users

13. **recommendations**
    - Personalized book recommendations
    - Based on order history and preferences

## 2. Relationships

### User Relationships
- **users → cart** (1:1) - Each user has one active cart
- **users → orders** (1:N) - User can have multiple orders
- **users → addresses** (1:N) - User can have multiple addresses
- **users → reviews** (1:N) - User can write multiple reviews
- **users → recommendations** (1:N) - User receives multiple recommendations

### Book Relationships
- **books → categories** (N:1) - Each book belongs to one category
- **books → authors** (N:N) - Books can have multiple authors, authors can write multiple books
- **books → book_authors** (1:N) - Junction table
- **books → cart_items** (1:N) - Book can be in multiple carts
- **books → order_items** (1:N) - Book can be in multiple orders
- **books → reviews** (1:N) - Book can have multiple reviews
- **books → recommendations** (1:N) - Book can be recommended multiple times

### Order Relationships
- **orders → order_items** (1:N) - Order contains multiple items
- **orders → payments** (1:N) - Order can have multiple payment attempts
- **orders → addresses** (N:1) - Order has one shipping address

### Cart Relationships
- **cart → cart_items** (1:N) - Cart contains multiple items

## 3. Key Features Mapping

### User Login
- **Tables**: users
- **Fields**: email, password_hash, login timestamps

### Browse Books
- **Tables**: books, categories, authors, book_authors
- **Features**: Filtering, sorting, pagination

### Browse Categories
- **Tables**: categories
- **Features**: Hierarchical navigation

### Add Books to Cart
- **Tables**: cart, cart_items
- **Features**: Quantity management, price calculation

### Place Orders
- **Tables**: orders, order_items, addresses
- **Features**: Order creation from cart, inventory updates

### Make Payments
- **Tables**: payments
- **Features**: Payment processing, status tracking

### View Order History
- **Tables**: orders, order_items
- **Features**: Order listing, filtering by date/status

### Buy Again Feature
- **Tables**: orders, order_items, cart
- **Features**: Copy previous order items to cart

### Recommendations
- **Tables**: recommendations, orders, order_items
- **Features**: Algorithm-based suggestions, purchase history analysis

## 4. Indexes Strategy

### Primary Indexes
- All primary keys (id columns)

### Foreign Key Indexes
- All foreign key columns for join performance

### Search Indexes
- books.title (B-tree)
- books.isbn (unique)
- authors.name (B-tree)
- users.email (unique)

### Composite Indexes
- (category_id, created_at) on books
- (user_id, created_at) on orders
- (user_id, status) on cart

### Full-Text Search
- books.title, books.description (GIN index for PostgreSQL full-text search)

## 5. Data Integrity

### Constraints
- NOT NULL on required fields
- UNIQUE constraints on email, ISBN
- CHECK constraints on prices (>= 0)
- CHECK constraints on quantities (> 0)
- CHECK constraints on ratings (1-5)

### Cascading Rules
- ON DELETE CASCADE for cart_items when cart is deleted
- ON DELETE SET NULL for optional foreign keys
- ON DELETE RESTRICT for books in orders (preserve history)

## 6. Scalability Considerations

### Partitioning Strategy
- **orders**: Partition by created_at (monthly/yearly)
- **order_items**: Partition by order creation date
- **recommendations**: Partition by user_id range

### Archival Strategy
- Move old orders (>2 years) to archive tables
- Keep order history accessible for "buy again"

### Caching Strategy
- Cache popular books
- Cache category tree
- Cache user cart
- Cache recent recommendations