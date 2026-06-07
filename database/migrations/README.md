# Database Migration Scripts

This directory contains PostgreSQL migration scripts for the eCommerce Bookstore application.

## Overview

The migration scripts are designed to create and manage the database schema for the bookstore application. They follow a versioned approach to ensure consistent database state across different environments.

## Migration Files

### V1__initial_schema.sql
**Version:** 1.0  
**Description:** Initial schema creation for all entities

This migration creates the complete database schema including:

#### Core Tables
- **users** - User accounts with authentication and profile information
- **addresses** - Shipping and billing addresses for users
- **categories** - Hierarchical category structure for books
- **books** - Main book catalog with pricing and inventory
- **book_authors** - Book author information (ElementCollection)

#### Review & Rating
- **reviews** - Customer reviews and ratings for books

#### Shopping Cart
- **carts** - Active shopping carts for users
- **cart_items** - Items in shopping carts

#### Order Management
- **orders** - Customer orders with status tracking
- **order_items** - Line items in orders
- **payments** - Payment transactions for orders

#### Recommendations
- **recommendations** - Personalized book recommendations

#### Features
- UUID support via `uuid-ossp` extension
- Comprehensive indexes for performance optimization
- Foreign key constraints for data integrity
- Check constraints for data validation
- Automatic timestamp updates via triggers
- Full-text search support for book titles
- Table and column comments for documentation

### V1__initial_schema_rollback.sql
**Description:** Rollback script for the initial schema

This script safely removes all tables, triggers, and functions created by the initial migration in the correct order to handle dependencies.

## How to Use

### Manual Execution

#### Apply Migration
```bash
# Connect to PostgreSQL
psql -U harsh_ibm -d bookstore

# Execute migration script
\i database/migrations/V1__initial_schema.sql
```

#### Rollback Migration
```bash
# Connect to PostgreSQL
psql -U harsh_ibm -d bookstore

# Execute rollback script
\i database/migrations/V1__initial_schema_rollback.sql
```

### Using psql Command Line
```bash
# Apply migration
psql -U harsh_ibm -d bookstore -f database/migrations/V1__initial_schema.sql

# Rollback migration
psql -U harsh_ibm -d bookstore -f database/migrations/V1__initial_schema_rollback.sql
```

### Verify Migration
```bash
# List all tables
psql -U harsh_ibm -d bookstore -c "\dt"

# Check table structure
psql -U harsh_ibm -d bookstore -c "\d users"

# View indexes
psql -U harsh_ibm -d bookstore -c "\di"
```

## Migration Strategy

### Development Environment
The application is currently configured with `spring.jpa.hibernate.ddl-auto=update`, which means:
- Hibernate automatically creates/updates the schema based on JPA entities
- Manual migrations are optional but recommended for production

### Production Environment
For production deployments, it's recommended to:
1. Set `spring.jpa.hibernate.ddl-auto=validate`
2. Use these migration scripts to manage schema changes
3. Test migrations in staging environment first
4. Keep rollback scripts ready for emergency situations

## Schema Highlights

### UUID Primary Keys
- `users`, `books`, `carts`, `orders`, `payments` use UUID for distributed system compatibility
- Other tables use BIGSERIAL for performance

### Indexes
- Email, ISBN, and slug fields are indexed for fast lookups
- Foreign keys are indexed for join performance
- Full-text search index on book titles
- Composite indexes for common query patterns

### Constraints
- NOT NULL constraints on required fields
- UNIQUE constraints on email, ISBN, slug, order_number
- CHECK constraints for data validation (ratings, prices, quantities)
- Foreign key constraints with appropriate CASCADE/RESTRICT rules

### Triggers
- Automatic `updated_at` timestamp updates for users, books, carts, and orders
- Implemented via PostgreSQL trigger function

### Enums
Implemented as VARCHAR with CHECK constraints:
- User roles: CUSTOMER, ADMIN, MODERATOR
- Address types: SHIPPING, BILLING, BOTH
- Order status: PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED, REFUNDED
- Payment methods: CREDIT_CARD, DEBIT_CARD, PAYPAL, STRIPE, CASH_ON_DELIVERY
- Payment status: PENDING, COMPLETED, FAILED, REFUNDED

## Best Practices

1. **Always backup** the database before running migrations
2. **Test migrations** in a development environment first
3. **Version control** all migration scripts
4. **Document changes** in migration file headers
5. **Keep rollback scripts** updated with forward migrations
6. **Use transactions** when applying multiple migrations
7. **Verify data integrity** after migrations

## Troubleshooting

### Migration Fails
```bash
# Check PostgreSQL logs
tail -f /opt/homebrew/var/log/postgresql@14.log

# Verify database connection
psql -U harsh_ibm -d bookstore -c "SELECT version();"

# Check existing tables
psql -U harsh_ibm -d bookstore -c "\dt"
```

### Rollback Issues
If rollback fails due to dependencies:
1. Check for active connections: `SELECT * FROM pg_stat_activity WHERE datname = 'bookstore';`
2. Terminate connections if needed: `SELECT pg_terminate_backend(pid) FROM pg_stat_activity WHERE datname = 'bookstore';`
3. Retry rollback script

## Future Migrations

When creating new migrations:
1. Follow naming convention: `V{version}__{description}.sql`
2. Create corresponding rollback script
3. Update this README with migration details
4. Test thoroughly before committing

## Contact

For questions or issues with migrations, please refer to the main project documentation or contact the development team.