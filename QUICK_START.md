# Quick Start Guide

## Prerequisites Status
✅ Java 23 installed (Java 21+ required)
❌ Maven not installed
❌ PostgreSQL status unknown

## Installation Steps

### 1. Install Maven (Required)

**For macOS:**
```bash
# Using Homebrew
brew install maven

# Verify installation
mvn -version
```

**Alternative - Download manually:**
1. Download from: https://maven.apache.org/download.cgi
2. Extract and add to PATH

### 2. Install PostgreSQL (Required)

**For macOS:**
```bash
# Using Homebrew
brew install postgresql@15

# Start PostgreSQL
brew services start postgresql@15

# Create database
createdb bookstore_db
```

### 3. Setup Database

```bash
# Navigate to project
cd ecommerce-bookstore-backend

# Run schema
psql -d bookstore_db -f database/schema/schema.sql

# (Optional) Load sample data
psql -d bookstore_db -f database/schema/sample_data.sql
```

### 4. Configure Application

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bookstore_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 5. Build and Run

```bash
# Clean and build
mvn clean install

# Run application
mvn spring-boot:run
```

### 6. Access Application

- **API Base URL:** http://localhost:8080
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **API Docs:** http://localhost:8080/api-docs

## Quick Test

Once running, test with:
```bash
# Get all categories
curl http://localhost:8080/categories

# Get all books
curl http://localhost:8080/books
```

## Using IDE (Alternative)

### IntelliJ IDEA / Eclipse:
1. Import as Maven project
2. Wait for dependencies to download
3. Run `BookstoreApplication.java`

### VS Code:
1. Install "Extension Pack for Java"
2. Install "Spring Boot Extension Pack"
3. Open project folder
4. Run from Spring Boot Dashboard

## Troubleshooting

### Maven not found
```bash
# Check if Maven is in PATH
echo $PATH

# Add Maven to PATH (add to ~/.zshrc or ~/.bash_profile)
export PATH="/path/to/maven/bin:$PATH"
```

### PostgreSQL connection error
- Verify PostgreSQL is running: `brew services list`
- Check credentials in application.properties
- Ensure database exists: `psql -l`

### Port 8080 already in use
Change port in application.properties:
```properties
server.port=8081
```

## Default Credentials (if sample data loaded)

**Admin User:**
- Email: admin@bookstore.com
- Password: admin123

**Regular User:**
- Email: john.doe@example.com
- Password: password123

## Next Steps

1. Open Swagger UI to explore all endpoints
2. Use Postman/Insomnia for API testing
3. Login to get JWT token
4. Use token in Authorization header: `Bearer <token>`

## Project Structure Overview

```
ecommerce-bookstore-backend/
├── src/main/java/com/bookstore/
│   ├── controller/     # 7 REST controllers
│   ├── service/        # 7 business services
│   ├── repository/     # 11 data repositories
│   ├── entity/         # 11 JPA entities
│   ├── dto/            # 12 DTO classes
│   ├── config/         # Security & OpenAPI config
│   ├── security/       # JWT authentication
│   └── exception/      # Global error handling
├── database/
│   └── schema/         # SQL scripts
└── pom.xml            # Maven dependencies
```

## Support

For detailed documentation, see:
- IMPLEMENTATION_COMPLETE.md - Full feature list
- API_DOCUMENTATION.md - API endpoint details
- DATABASE_DESIGN.md - Database schema details

---
Made with Bob