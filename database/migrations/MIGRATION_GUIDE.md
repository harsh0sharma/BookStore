# Database Migration Quick Reference Guide

## Prerequisites

- PostgreSQL 14+ installed
- Database `bookstore` created
- User `harsh_ibm` with appropriate permissions

## Quick Start

### 1. Apply Initial Schema
```bash
cd ecommerce-bookstore-backend
psql -U harsh_ibm -d bookstore -f database/migrations/V1__initial_schema.sql
```

### 2. Verify Installation
```bash
# Check all tables were created
psql -U harsh_ibm -d bookstore -c "SELECT tablename FROM pg_tables WHERE schemaname = 'public' ORDER BY tablename;"

# Expected output: 12 tables
# - addresses
# - book_authors
# - books
# - cart_items
# - carts
# - categories
# - order_items
# - orders
# - payments
# - recommendations
# - reviews
# - users
```

### 3. Check Schema Version
```bash
# Count tables
psql -U harsh_ibm -d bookstore -c "SELECT COUNT(*) as table_count FROM information_schema.tables WHERE table_schema = 'public';"

# Check indexes
psql -U harsh_ibm -d bookstore -c "SELECT COUNT(*) as index_count FROM pg_indexes WHERE schemaname = 'public';"
```

## Common Operations

### View Table Structure
```bash
# View users table
psql -U harsh_ibm -d bookstore -c "\d users"

# View books table with indexes
psql -U harsh_ibm -d bookstore -c "\d+ books"

# View all foreign keys
psql -U harsh_ibm -d bookstore -c "SELECT conname, conrelid::regclass, confrelid::regclass FROM pg_constraint WHERE contype = 'f';"
```

### Check Constraints
```bash
# View all check constraints
psql -U harsh_ibm -d bookstore -c "SELECT conname, conrelid::regclass, pg_get_constraintdef(oid) FROM pg_constraint WHERE contype = 'c';"

# View unique constraints
psql -U harsh_ibm -d bookstore -c "SELECT conname, conrelid::regclass FROM pg_constraint WHERE contype = 'u';"
```

### View Triggers
```bash
# List all triggers
psql -U harsh_ibm -d bookstore -c "SELECT tgname, tgrelid::regclass, tgtype FROM pg_trigger WHERE tgisinternal = false;"

# View trigger definition
psql -U harsh_ibm -d bookstore -c "\sf update_updated_at_column"
```

### Database Statistics
```bash
# Table sizes
psql -U harsh_ibm -d bookstore -c "SELECT schemaname, tablename, pg_size_pretty(pg_total_relation_size(schemaname||'.'||tablename)) AS size FROM pg_tables WHERE schemaname = 'public' ORDER BY pg_total_relation_size(schemaname||'.'||tablename) DESC;"

# Row counts
psql -U harsh_ibm -d bookstore -c "SELECT schemaname, tablename, n_live_tup FROM pg_stat_user_tables WHERE schemaname = 'public' ORDER BY n_live_tup DESC;"
```

## Rollback Procedures

### Complete Rollback
```bash
# Remove all tables and objects
psql -U harsh_ibm -d bookstore -f database/migrations/V1__initial_schema_rollback.sql
```

### Selective Rollback
```bash
# Drop specific table (be careful with dependencies!)
psql -U harsh_ibm -d bookstore -c "DROP TABLE IF EXISTS recommendations CASCADE;"

# Drop and recreate a table
psql -U harsh_ibm -d bookstore << EOF
DROP TABLE IF EXISTS recommendations CASCADE;
CREATE TABLE recommendations (
    -- table definition here
);
EOF
```

## Testing Migrations

### Dry Run (Transaction Rollback)
```bash
# Test migration without committing
psql -U harsh_ibm -d bookstore << EOF
BEGIN;
\i database/migrations/V1__initial_schema.sql
-- Review output
ROLLBACK;
EOF
```

### Backup Before Migration
```bash
# Create backup
pg_dump -U harsh_ibm -d bookstore -F c -f bookstore_backup_$(date +%Y%m%d_%H%M%S).dump

# Restore if needed
pg_restore -U harsh_ibm -d bookstore -c bookstore_backup_YYYYMMDD_HHMMSS.dump
```

## Troubleshooting

### Migration Fails - Table Already Exists
```bash
# Check existing tables
psql -U harsh_ibm -d bookstore -c "\dt"

# Option 1: Drop existing tables first
psql -U harsh_ibm -d bookstore -f database/migrations/V1__initial_schema_rollback.sql

# Option 2: Use IF NOT EXISTS (modify migration script)
```

### Permission Denied
```bash
# Grant permissions to user
psql -U postgres -d bookstore << EOF
GRANT ALL PRIVILEGES ON DATABASE bookstore TO harsh_ibm;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO harsh_ibm;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO harsh_ibm;
EOF
```

### UUID Extension Not Available
```bash
# Install extension as superuser
psql -U postgres -d bookstore -c "CREATE EXTENSION IF NOT EXISTS \"uuid-ossp\";"
```

### Connection Issues
```bash
# Test connection
psql -U harsh_ibm -d bookstore -c "SELECT current_database(), current_user, version();"

# Check PostgreSQL is running
brew services list | grep postgresql

# Start PostgreSQL if needed
brew services start postgresql@14
```

## Performance Optimization

### Analyze Tables After Migration
```bash
# Analyze all tables
psql -U harsh_ibm -d bookstore -c "ANALYZE;"

# Analyze specific table
psql -U harsh_ibm -d bookstore -c "ANALYZE books;"

# Vacuum and analyze
psql -U harsh_ibm -d bookstore -c "VACUUM ANALYZE;"
```

### Check Index Usage
```bash
# View index statistics
psql -U harsh_ibm -d bookstore -c "SELECT schemaname, tablename, indexname, idx_scan, idx_tup_read, idx_tup_fetch FROM pg_stat_user_indexes WHERE schemaname = 'public' ORDER BY idx_scan DESC;"

# Find unused indexes
psql -U harsh_ibm -d bookstore -c "SELECT schemaname, tablename, indexname FROM pg_stat_user_indexes WHERE idx_scan = 0 AND schemaname = 'public';"
```

## Integration with Spring Boot

### Current Configuration
The application uses `spring.jpa.hibernate.ddl-auto=update`, which means:
- Hibernate manages schema automatically
- Manual migrations are optional
- Useful for development

### Production Configuration
For production, update `application.properties`:
```properties
# Validate schema matches entities
spring.jpa.hibernate.ddl-auto=validate

# Show SQL for debugging
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false

# Disable schema generation
spring.jpa.properties.hibernate.hbm2ddl.auto=validate
```

### Switching to Manual Migrations
1. Apply migration script manually
2. Set `ddl-auto=validate` in application.properties
3. Restart application
4. Verify no schema validation errors

## Monitoring

### Active Connections
```bash
# View active connections
psql -U harsh_ibm -d bookstore -c "SELECT pid, usename, application_name, client_addr, state, query FROM pg_stat_activity WHERE datname = 'bookstore';"

# Kill specific connection
psql -U harsh_ibm -d bookstore -c "SELECT pg_terminate_backend(PID);"
```

### Lock Monitoring
```bash
# View locks
psql -U harsh_ibm -d bookstore -c "SELECT locktype, relation::regclass, mode, granted FROM pg_locks WHERE database = (SELECT oid FROM pg_database WHERE datname = 'bookstore');"
```

## Best Practices Checklist

- [ ] Backup database before migration
- [ ] Test migration in development first
- [ ] Review migration script for errors
- [ ] Check for naming conflicts
- [ ] Verify foreign key relationships
- [ ] Test rollback script
- [ ] Document migration in README
- [ ] Update application.properties if needed
- [ ] Run ANALYZE after migration
- [ ] Monitor application logs after deployment

## Additional Resources

- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Spring Boot JPA Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/data.html#data.sql.jpa-and-spring-data)
- [Flyway Migration Tool](https://flywaydb.org/) - Consider for automated migrations
- [Liquibase](https://www.liquibase.org/) - Alternative migration tool

## Support

For issues or questions:
1. Check PostgreSQL logs: `/opt/homebrew/var/log/postgresql@14.log`
2. Review Spring Boot logs in the application
3. Consult the main project README
4. Contact the development team