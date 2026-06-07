# Spring Boot Project Setup Guide for IntelliJ IDEA

## Prerequisites

Before opening the project in IntelliJ IDEA, ensure you have:

1. **Java 21** installed
   ```bash
   java -version
   # Should show: java version "21.x.x"
   ```

2. **Maven** installed (or use IntelliJ's bundled Maven)
   ```bash
   mvn -version
   ```

3. **PostgreSQL** installed and running
   ```bash
   # Default port: 5432
   ```

4. **IntelliJ IDEA** (Community or Ultimate Edition)

## Project Structure

```
ecommerce-bookstore-backend/
├── pom.xml                          # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/bookstore/
│   │   │       ├── BookstoreApplication.java
│   │   │       ├── config/
│   │   │       │   └── SecurityConfig.java
│   │   │       ├── controller/
│   │   │       │   ├── AuthController.java
│   │   │       │   └── BookController.java
│   │   │       ├── dto/
│   │   │       │   ├── ApiResponse.java
│   │   │       │   ├── ErrorResponse.java
│   │   │       │   ├── PaginationResponse.java
│   │   │       │   ├── AuthDTOs.java
│   │   │       │   ├── BookDTOs.java
│   │   │       │   ├── CartDTOs.java
│   │   │       │   ├── OrderDTOs.java
│   │   │       │   ├── PaymentDTOs.java
│   │   │       │   ├── CategoryDTO.java
│   │   │       │   └── RecommendationDTO.java
│   │   │       ├── entity/
│   │   │       │   ├── User.java
│   │   │       │   ├── Book.java
│   │   │       │   ├── Category.java
│   │   │       │   ├── Review.java
│   │   │       │   ├── Cart.java
│   │   │       │   ├── CartItem.java
│   │   │       │   ├── Order.java
│   │   │       │   ├── OrderItem.java
│   │   │       │   ├── Address.java
│   │   │       │   ├── Payment.java
│   │   │       │   └── Recommendation.java
│   │   │       ├── exception/
│   │   │       │   ├── ResourceNotFoundException.java
│   │   │       │   ├── BadRequestException.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       ├── repository/
│   │   │       │   ├── UserRepository.java
│   │   │       │   ├── BookRepository.java
│   │   │       │   ├── CategoryRepository.java
│   │   │       │   ├── CartRepository.java
│   │   │       │   ├── CartItemRepository.java
│   │   │       │   ├── OrderRepository.java
│   │   │       │   ├── PaymentRepository.java
│   │   │       │   └── RecommendationRepository.java
│   │   │       ├── security/
│   │   │       │   ├── JwtTokenProvider.java
│   │   │       │   ├── JwtAuthenticationFilter.java
│   │   │       │   └── CustomUserDetailsService.java
│   │   │       └── service/
│   │   │           ├── AuthService.java
│   │   │           └── BookService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/bookstore/
└── database/
    └── schema/
        ├── schema.sql
        └── sample_data.sql
```

## Step-by-Step Setup

### 1. Database Setup

Create the PostgreSQL database:

```sql
-- Connect to PostgreSQL
psql -U postgres

-- Create database
CREATE DATABASE bookstore_db;

-- Connect to the database
\c bookstore_db

-- Run the schema (from database/schema/schema.sql)
-- Then run sample data (from database/schema/sample_data.sql)
```

### 2. Configure Application Properties

Edit `src/main/resources/application.properties`:

```properties
# Update these with your PostgreSQL credentials
spring.datasource.url=jdbc:postgresql://localhost:5432/bookstore_db
spring.datasource.username=postgres
spring.datasource.password=your_password_here

# Generate a secure JWT secret (minimum 256 bits)
jwt.secret=your-secure-secret-key-at-least-256-bits-long-change-this-in-production
```

### 3. Open Project in IntelliJ IDEA

#### Option A: From IntelliJ Welcome Screen
1. Click **Open**
2. Navigate to `ecommerce-bookstore-backend` folder
3. Select the folder and click **OK**
4. IntelliJ will detect the `pom.xml` and import as Maven project

#### Option B: From Command Line
```bash
cd ecommerce-bookstore-backend
idea .
# Or on macOS:
open -a "IntelliJ IDEA" .
```

#### Option C: Import Maven Project
1. Open IntelliJ IDEA
2. **File** → **New** → **Project from Existing Sources**
3. Select `ecommerce-bookstore-backend/pom.xml`
4. Click **Open as Project**
5. IntelliJ will import Maven dependencies automatically

### 4. Configure IntelliJ IDEA

#### Set Project SDK
1. **File** → **Project Structure** (Ctrl+Alt+Shift+S / Cmd+;)
2. **Project** → **SDK**: Select Java 21
3. **Project language level**: 21
4. Click **Apply** and **OK**

#### Enable Annotation Processing (for Lombok)
1. **File** → **Settings** (Ctrl+Alt+S / Cmd+,)
2. **Build, Execution, Deployment** → **Compiler** → **Annotation Processors**
3. Check **Enable annotation processing**
4. Click **Apply** and **OK**

#### Install Lombok Plugin (if not already installed)
1. **File** → **Settings** → **Plugins**
2. Search for "Lombok"
3. Install and restart IntelliJ

### 5. Build the Project

#### Using IntelliJ
1. **View** → **Tool Windows** → **Maven**
2. Click **Reload All Maven Projects** (circular arrow icon)
3. Expand **Lifecycle**
4. Double-click **clean** then **install**

#### Using Terminal in IntelliJ
```bash
mvn clean install
```

### 6. Run the Application

#### Option A: Using IntelliJ Run Configuration
1. Open `BookstoreApplication.java`
2. Right-click on the class
3. Select **Run 'BookstoreApplication'**

#### Option B: Using Maven
1. Open Maven tool window
2. Expand **Plugins** → **spring-boot**
3. Double-click **spring-boot:run**

#### Option C: Using Terminal
```bash
mvn spring-boot:run
```

### 7. Verify Application is Running

The application should start on port 8080. Check the console output for:

```
Started BookstoreApplication in X.XXX seconds
```

Access the application:
- **API Base URL**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

### 8. Test the API

#### Using curl:
```bash
# Get all books
curl http://localhost:8080/books?page=1&limit=20

# Search books
curl http://localhost:8080/books/search?q=harry&page=1&limit=10

# Get book by ID (replace with actual UUID from database)
curl http://localhost:8080/books/{book-uuid}
```

#### Using Swagger UI:
1. Open http://localhost:8080/swagger-ui.html
2. Explore and test all endpoints interactively

## Troubleshooting

### Issue: "Cannot resolve symbol" errors
**Solution**: 
- Reload Maven project: Right-click `pom.xml` → **Maven** → **Reload Project**
- Invalidate caches: **File** → **Invalidate Caches** → **Invalidate and Restart**

### Issue: Lombok not working
**Solution**:
- Ensure Lombok plugin is installed
- Enable annotation processing (see step 4 above)
- Rebuild project: **Build** → **Rebuild Project**

### Issue: Database connection error
**Solution**:
- Verify PostgreSQL is running: `pg_isready`
- Check credentials in `application.properties`
- Ensure database `bookstore_db` exists
- Run schema.sql to create tables

### Issue: Port 8080 already in use
**Solution**:
- Change port in `application.properties`: `server.port=8081`
- Or kill process using port 8080

### Issue: JWT secret error
**Solution**:
- Ensure `jwt.secret` in `application.properties` is at least 256 bits (32 characters)
- Example: `jwt.secret=my-super-secret-key-for-jwt-token-generation-minimum-256-bits`

## IntelliJ IDEA Tips

### Useful Shortcuts
- **Run Application**: Shift+F10 (Windows/Linux) or Ctrl+R (macOS)
- **Debug Application**: Shift+F9 (Windows/Linux) or Ctrl+D (macOS)
- **Stop Application**: Ctrl+F2 (Windows/Linux) or Cmd+F2 (macOS)
- **Reload Maven**: Ctrl+Shift+O (Windows/Linux) or Cmd+Shift+I (macOS)

### Recommended Plugins
- **Lombok** - For annotation processing
- **Spring Boot Assistant** - Enhanced Spring Boot support
- **Database Navigator** - Database management
- **Rainbow Brackets** - Better code readability
- **Key Promoter X** - Learn shortcuts

### Database Tool Window
1. **View** → **Tool Windows** → **Database**
2. Click **+** → **Data Source** → **PostgreSQL**
3. Enter connection details
4. Test connection and apply

## Next Steps

1. **Complete remaining services**: Cart, Order, Payment, Recommendation
2. **Add more controllers**: Category, Cart, Order, Payment, Recommendation
3. **Write unit tests**: Use JUnit 5 and Mockito
4. **Add integration tests**: Use @SpringBootTest
5. **Configure CORS**: If building a frontend
6. **Add API documentation**: Enhance Swagger annotations
7. **Implement caching**: Use Spring Cache with Redis
8. **Add monitoring**: Spring Boot Actuator
9. **Set up CI/CD**: GitHub Actions or Jenkins
10. **Deploy**: Docker, Kubernetes, or cloud platform

## Project Dependencies

All dependencies are managed in `pom.xml`:

- **Spring Boot 3.2.0** - Framework
- **Spring Web** - REST API
- **Spring Data JPA** - Database access
- **Spring Security** - Authentication & Authorization
- **PostgreSQL Driver** - Database driver
- **Lombok** - Reduce boilerplate
- **JWT (jjwt 0.12.3)** - Token generation
- **SpringDoc OpenAPI 2.3.0** - API documentation
- **Validation** - Bean validation

## Support

For issues or questions:
1. Check `SPRING_BOOT_IMPLEMENTATION.md` for detailed implementation guide
2. Review IntelliJ IDEA logs: **Help** → **Show Log in Finder/Explorer**
3. Check application logs in IntelliJ console
4. Verify all prerequisites are met

## Success Checklist

- [ ] Java 21 installed and configured
- [ ] PostgreSQL running with bookstore_db created
- [ ] Schema and sample data loaded
- [ ] application.properties configured
- [ ] Project opened in IntelliJ IDEA
- [ ] Maven dependencies downloaded
- [ ] Lombok plugin installed and annotation processing enabled
- [ ] Project builds successfully (mvn clean install)
- [ ] Application starts without errors
- [ ] Swagger UI accessible at http://localhost:8080/swagger-ui.html
- [ ] API endpoints responding correctly

Once all items are checked, your Spring Boot application is ready for development! 🚀