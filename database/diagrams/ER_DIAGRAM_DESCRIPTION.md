# Entity-Relationship Diagram Description
## eCommerce Bookstore Database

## Overview
This document provides a textual description of the Entity-Relationship (ER) diagram for the eCommerce bookstore database. The diagram illustrates the relationships between all entities and their cardinalities.

---

## Entities and Attributes

### 1. USERS
**Primary Key:** id (UUID)

**Attributes:**
- id (UUID, PK)
- email (VARCHAR, UNIQUE, NOT NULL)
- password_hash (VARCHAR, NOT NULL)
- first_name (VARCHAR, NOT NULL)
- last_name (VARCHAR, NOT NULL)
- phone (VARCHAR)
- role (ENUM: customer, admin, moderator)
- is_active (BOOLEAN)
- email_verified (BOOLEAN)
- last_login_at (TIMESTAMP)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

---

### 2. CATEGORIES
**Primary Key:** id (SERIAL)

**Attributes:**
- id (SERIAL, PK)
- name (VARCHAR, UNIQUE, NOT NULL)
- slug (VARCHAR, UNIQUE, NOT NULL)
- description (TEXT)
- parent_id (INTEGER, FK → categories.id)
- image_url (VARCHAR)
- is_active (BOOLEAN)
- display_order (INTEGER)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

**Self-Referencing:** parent_id references categories.id for hierarchical structure

---

### 3. AUTHORS
**Primary Key:** id (SERIAL)

**Attributes:**
- id (SERIAL, PK)
- name (VARCHAR, NOT NULL)
- biography (TEXT)
- birth_date (DATE)
- nationality (VARCHAR)
- website_url (VARCHAR)
- image_url (VARCHAR)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

---

### 4. BOOKS
**Primary Key:** id (UUID)

**Attributes:**
- id (UUID, PK)
- isbn (VARCHAR, UNIQUE, NOT NULL)
- title (VARCHAR, NOT NULL)
- subtitle (VARCHAR)
- description (TEXT)
- category_id (INTEGER, FK → categories.id, NOT NULL)
- publisher (VARCHAR)
- publication_date (DATE)
- language (VARCHAR)
- pages (INTEGER)
- format (VARCHAR)
- price (DECIMAL, NOT NULL)
- discount_percentage (DECIMAL)
- stock_quantity (INTEGER, NOT NULL)
- cover_image_url (VARCHAR)
- is_active (BOOLEAN)
- is_featured (BOOLEAN)
- average_rating (DECIMAL)
- total_reviews (INTEGER)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

---

### 5. BOOK_AUTHORS (Junction Table)
**Composite Primary Key:** (book_id, author_id)

**Attributes:**
- book_id (UUID, PK, FK → books.id)
- author_id (INTEGER, PK, FK → authors.id)
- author_order (INTEGER)

---

### 6. ADDRESSES
**Primary Key:** id (SERIAL)

**Attributes:**
- id (SERIAL, PK)
- user_id (UUID, FK → users.id, NOT NULL)
- address_type (ENUM: shipping, billing, both)
- full_name (VARCHAR, NOT NULL)
- phone (VARCHAR, NOT NULL)
- address_line1 (VARCHAR, NOT NULL)
- address_line2 (VARCHAR)
- city (VARCHAR, NOT NULL)
- state (VARCHAR, NOT NULL)
- postal_code (VARCHAR, NOT NULL)
- country (VARCHAR, NOT NULL)
- is_default (BOOLEAN)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

---

### 7. CART
**Primary Key:** id (UUID)

**Attributes:**
- id (UUID, PK)
- user_id (UUID, FK → users.id, UNIQUE, NOT NULL)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

---

### 8. CART_ITEMS
**Primary Key:** id (SERIAL)

**Attributes:**
- id (SERIAL, PK)
- cart_id (UUID, FK → cart.id, NOT NULL)
- book_id (UUID, FK → books.id, NOT NULL)
- quantity (INTEGER, NOT NULL)
- added_at (TIMESTAMP)

**Unique Constraint:** (cart_id, book_id)

---

### 9. ORDERS
**Primary Key:** id (UUID)

**Attributes:**
- id (UUID, PK)
- order_number (VARCHAR, UNIQUE, NOT NULL)
- user_id (UUID, FK → users.id, NOT NULL)
- shipping_address_id (INTEGER, FK → addresses.id, NOT NULL)
- billing_address_id (INTEGER, FK → addresses.id, NOT NULL)
- status (ENUM: pending, processing, shipped, delivered, cancelled, refunded)
- subtotal (DECIMAL, NOT NULL)
- discount_amount (DECIMAL)
- tax_amount (DECIMAL)
- shipping_cost (DECIMAL)
- total_amount (DECIMAL, NOT NULL)
- notes (TEXT)
- shipped_at (TIMESTAMP)
- delivered_at (TIMESTAMP)
- cancelled_at (TIMESTAMP)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

---

### 10. ORDER_ITEMS
**Primary Key:** id (SERIAL)

**Attributes:**
- id (SERIAL, PK)
- order_id (UUID, FK → orders.id, NOT NULL)
- book_id (UUID, FK → books.id, NOT NULL)
- quantity (INTEGER, NOT NULL)
- unit_price (DECIMAL, NOT NULL)
- discount_amount (DECIMAL)
- total_price (DECIMAL, NOT NULL)
- created_at (TIMESTAMP)

---

### 11. PAYMENTS
**Primary Key:** id (UUID)

**Attributes:**
- id (UUID, PK)
- order_id (UUID, FK → orders.id, NOT NULL)
- payment_method (ENUM: credit_card, debit_card, paypal, stripe, cash_on_delivery)
- payment_status (ENUM: pending, completed, failed, refunded)
- amount (DECIMAL, NOT NULL)
- transaction_id (VARCHAR, UNIQUE)
- payment_gateway_response (JSONB)
- paid_at (TIMESTAMP)
- refunded_at (TIMESTAMP)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

---

### 12. REVIEWS
**Primary Key:** id (SERIAL)

**Attributes:**
- id (SERIAL, PK)
- book_id (UUID, FK → books.id, NOT NULL)
- user_id (UUID, FK → users.id, NOT NULL)
- order_id (UUID, FK → orders.id)
- rating (INTEGER, NOT NULL, 1-5)
- title (VARCHAR)
- comment (TEXT)
- is_verified_purchase (BOOLEAN)
- helpful_count (INTEGER)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

**Unique Constraint:** (book_id, user_id)

---

### 13. RECOMMENDATIONS
**Primary Key:** id (SERIAL)

**Attributes:**
- id (SERIAL, PK)
- user_id (UUID, FK → users.id, NOT NULL)
- book_id (UUID, FK → books.id, NOT NULL)
- recommendation_score (DECIMAL, 0-1)
- recommendation_reason (VARCHAR)
- based_on_book_id (UUID, FK → books.id)
- is_active (BOOLEAN)
- created_at (TIMESTAMP)

**Unique Constraint:** (user_id, book_id)

---

## Relationships

### 1. USERS ↔ CART (1:1)
- **Relationship:** One user has one active cart
- **Cardinality:** 1:1
- **Foreign Key:** cart.user_id → users.id
- **Delete Rule:** CASCADE (delete cart when user is deleted)

### 2. USERS ↔ ORDERS (1:N)
- **Relationship:** One user can place many orders
- **Cardinality:** 1:N
- **Foreign Key:** orders.user_id → users.id
- **Delete Rule:** RESTRICT (prevent user deletion if orders exist)

### 3. USERS ↔ ADDRESSES (1:N)
- **Relationship:** One user can have multiple addresses
- **Cardinality:** 1:N
- **Foreign Key:** addresses.user_id → users.id
- **Delete Rule:** CASCADE (delete addresses when user is deleted)

### 4. USERS ↔ REVIEWS (1:N)
- **Relationship:** One user can write many reviews
- **Cardinality:** 1:N
- **Foreign Key:** reviews.user_id → users.id
- **Delete Rule:** CASCADE (delete reviews when user is deleted)

### 5. USERS ↔ RECOMMENDATIONS (1:N)
- **Relationship:** One user receives many recommendations
- **Cardinality:** 1:N
- **Foreign Key:** recommendations.user_id → users.id
- **Delete Rule:** CASCADE (delete recommendations when user is deleted)

### 6. CATEGORIES ↔ BOOKS (1:N)
- **Relationship:** One category contains many books
- **Cardinality:** 1:N
- **Foreign Key:** books.category_id → categories.id
- **Delete Rule:** RESTRICT (prevent category deletion if books exist)

### 7. CATEGORIES ↔ CATEGORIES (Self-Referencing, 1:N)
- **Relationship:** One category can have many subcategories
- **Cardinality:** 1:N
- **Foreign Key:** categories.parent_id → categories.id
- **Delete Rule:** SET NULL (remove parent reference if parent is deleted)

### 8. BOOKS ↔ AUTHORS (N:N via BOOK_AUTHORS)
- **Relationship:** Books can have multiple authors, authors can write multiple books
- **Cardinality:** N:N
- **Junction Table:** book_authors
- **Foreign Keys:** 
  - book_authors.book_id → books.id
  - book_authors.author_id → authors.id
- **Delete Rule:** CASCADE (delete junction records when book or author is deleted)

### 9. CART ↔ CART_ITEMS (1:N)
- **Relationship:** One cart contains many items
- **Cardinality:** 1:N
- **Foreign Key:** cart_items.cart_id → cart.id
- **Delete Rule:** CASCADE (delete items when cart is deleted)

### 10. BOOKS ↔ CART_ITEMS (1:N)
- **Relationship:** One book can be in many carts
- **Cardinality:** 1:N
- **Foreign Key:** cart_items.book_id → books.id
- **Delete Rule:** CASCADE (remove from cart if book is deleted)

### 11. ORDERS ↔ ORDER_ITEMS (1:N)
- **Relationship:** One order contains many items
- **Cardinality:** 1:N
- **Foreign Key:** order_items.order_id → orders.id
- **Delete Rule:** RESTRICT (preserve order history)

### 12. BOOKS ↔ ORDER_ITEMS (1:N)
- **Relationship:** One book can be in many orders
- **Cardinality:** 1:N
- **Foreign Key:** order_items.book_id → books.id
- **Delete Rule:** RESTRICT (preserve order history)

### 13. ORDERS ↔ PAYMENTS (1:N)
- **Relationship:** One order can have multiple payment attempts
- **Cardinality:** 1:N
- **Foreign Key:** payments.order_id → orders.id
- **Delete Rule:** RESTRICT (preserve payment history)

### 14. ORDERS ↔ ADDRESSES (N:1 for shipping)
- **Relationship:** Many orders can use one shipping address
- **Cardinality:** N:1
- **Foreign Key:** orders.shipping_address_id → addresses.id
- **Delete Rule:** RESTRICT (prevent address deletion if used in orders)

### 15. ORDERS ↔ ADDRESSES (N:1 for billing)
- **Relationship:** Many orders can use one billing address
- **Cardinality:** N:1
- **Foreign Key:** orders.billing_address_id → addresses.id
- **Delete Rule:** RESTRICT (prevent address deletion if used in orders)

### 16. BOOKS ↔ REVIEWS (1:N)
- **Relationship:** One book can have many reviews
- **Cardinality:** 1:N
- **Foreign Key:** reviews.book_id → books.id
- **Delete Rule:** CASCADE (delete reviews when book is deleted)

### 17. ORDERS ↔ REVIEWS (1:N)
- **Relationship:** One order can have multiple reviews (one per book)
- **Cardinality:** 1:N
- **Foreign Key:** reviews.order_id → orders.id
- **Delete Rule:** SET NULL (keep review even if order is deleted)

### 18. BOOKS ↔ RECOMMENDATIONS (1:N)
- **Relationship:** One book can be recommended to many users
- **Cardinality:** 1:N
- **Foreign Key:** recommendations.book_id → books.id
- **Delete Rule:** CASCADE (delete recommendations when book is deleted)

### 19. BOOKS ↔ RECOMMENDATIONS (1:N for based_on)
- **Relationship:** Recommendations can be based on another book
- **Cardinality:** 1:N
- **Foreign Key:** recommendations.based_on_book_id → books.id
- **Delete Rule:** SET NULL (keep recommendation even if source book is deleted)

---

## ER Diagram Visual Representation

```
┌─────────────┐
│   USERS     │
│ (PK: id)    │
└──────┬──────┘
       │
       │ 1:1
       ├──────────────────┐
       │                  │
       ▼                  ▼
┌─────────────┐    ┌─────────────┐
│    CART     │    │  ADDRESSES  │
│ (PK: id)    │    │ (PK: id)    │
│ (FK: user)  │    │ (FK: user)  │
└──────┬──────┘    └──────┬──────┘
       │                  │
       │ 1:N              │ N:1
       ▼                  │
┌─────────────┐           │
│ CART_ITEMS  │           │
│ (PK: id)    │           │
│ (FK: cart)  │           │
│ (FK: book)  │           │
└──────┬──────┘           │
       │                  │
       │                  │
       │                  ▼
       │           ┌─────────────┐
       │           │   ORDERS    │◄──────┐
       │           │ (PK: id)    │       │
       │           │ (FK: user)  │       │
       │           │ (FK: ship)  │       │
       │           │ (FK: bill)  │       │
       │           └──────┬──────┘       │
       │                  │              │
       │                  │ 1:N          │ 1:N
       │                  ▼              │
       │           ┌─────────────┐       │
       │           │ORDER_ITEMS  │       │
       │           │ (PK: id)    │       │
       │           │ (FK: order) │       │
       │           │ (FK: book)  │       │
       │           └──────┬──────┘       │
       │                  │              │
       │                  │              │
       └──────────────────┼──────────────┘
                          │
                          ▼
                   ┌─────────────┐
                   │   BOOKS     │
                   │ (PK: id)    │
                   │ (FK: cat)   │
                   └──────┬──────┘
                          │
         ┌────────────────┼────────────────┐
         │                │                │
         │ N:N            │ 1:N            │ 1:N
         ▼                ▼                ▼
  ┌─────────────┐  ┌─────────────┐  ┌──────────────┐
  │BOOK_AUTHORS │  │  REVIEWS    │  │RECOMMENDA-   │
  │ (PK: comp)  │  │ (PK: id)    │  │TIONS         │
  │ (FK: book)  │  │ (FK: book)  │  │ (PK: id)     │
  │ (FK: author)│  │ (FK: user)  │  │ (FK: user)   │
  └──────┬──────┘  │ (FK: order) │  │ (FK: book)   │
         │         └─────────────┘  └──────────────┘
         │ N:N
         ▼
  ┌─────────────┐
  │  AUTHORS    │
  │ (PK: id)    │
  └─────────────┘

  ┌─────────────┐
  │ CATEGORIES  │◄──┐
  │ (PK: id)    │   │ Self-referencing
  │ (FK: parent)│───┘ (parent_id)
  └──────┬──────┘
         │ 1:N
         ▼
    (to BOOKS)

  ┌─────────────┐
  │  PAYMENTS   │
  │ (PK: id)    │
  │ (FK: order) │
  └─────────────┘
         ▲
         │ 1:N
         │
    (from ORDERS)
```

---

## Key Design Decisions

### 1. UUID vs Serial IDs
- **UUID:** Used for users, books, cart, orders, payments (distributed system ready)
- **Serial:** Used for categories, authors, addresses, reviews (simpler, sequential)

### 2. Soft Deletes
- `is_active` flags on users, books, categories for soft deletion
- Preserves referential integrity and historical data

### 3. Historical Pricing
- `order_items` stores `unit_price` at time of purchase
- Protects against price changes affecting order history

### 4. Denormalization
- `average_rating` and `total_reviews` in books table
- Updated via triggers for performance

### 5. Flexible Addresses
- Separate shipping and billing addresses per order
- Reusable address records

### 6. Recommendation System
- `recommendation_score` for ranking
- `based_on_book_id` for collaborative filtering
- `is_active` for managing recommendation lifecycle

### 7. Payment Flexibility
- Multiple payment attempts per order
- JSONB for gateway-specific data
- Transaction ID for reconciliation

---

## Cardinality Summary

| Relationship | Cardinality | Type |
|-------------|-------------|------|
| Users → Cart | 1:1 | Identifying |
| Users → Orders | 1:N | Non-identifying |
| Users → Addresses | 1:N | Non-identifying |
| Users → Reviews | 1:N | Non-identifying |
| Users → Recommendations | 1:N | Non-identifying |
| Categories → Books | 1:N | Non-identifying |
| Categories → Categories | 1:N | Self-referencing |
| Books ↔ Authors | N:N | Many-to-many |
| Cart → Cart Items | 1:N | Identifying |
| Books → Cart Items | 1:N | Non-identifying |
| Orders → Order Items | 1:N | Identifying |
| Books → Order Items | 1:N | Non-identifying |
| Orders → Payments | 1:N | Non-identifying |
| Orders → Addresses | N:1 | Non-identifying |
| Books → Reviews | 1:N | Non-identifying |
| Books → Recommendations | 1:N | Non-identifying |

---

## Notes

- All timestamps use `TIMESTAMP WITH TIME ZONE` for timezone awareness
- Triggers automatically update `updated_at` fields
- Full-text search indexes on book title and description
- Composite indexes for common query patterns
- Check constraints ensure data validity
- Foreign key constraints maintain referential integrity