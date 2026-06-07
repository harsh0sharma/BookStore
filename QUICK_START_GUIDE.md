# Quick Start Guide - eCommerce Bookstore API

## 🚀 Application Status
- **Running on:** http://localhost:8082
- **Swagger UI:** http://localhost:8082/swagger-ui/index.html
- **Status:** ✅ Fully Operational with Dummy Data

## 📊 Database Summary
The database now contains:
- **6 Users** (1 admin, 5 customers - all with password: `password123`)
- **8 Categories** (2 root categories with subcategories)
- **13 Books** (across all categories)
- **5 Addresses**
- **3 Active Carts** with items
- **4 Orders** (various statuses)
- **7 Reviews**
- **5 Recommendations**

## 🔑 Test User Credentials

All users have the same password: **`password123`**

| Email | Role | Name |
|-------|------|------|
| admin@bookstore.com | ADMIN | Admin User |
| test@example.com | CUSTOMER | Test User |
| john.doe@example.com | CUSTOMER | John Doe |
| jane.smith@example.com | CUSTOMER | Jane Smith |
| bob.wilson@example.com | CUSTOMER | Bob Wilson |
| alice.brown@example.com | CUSTOMER | Alice Brown |

## 📚 Quick API Tests

### 1. Public Endpoints (No Authentication Required)

#### Get All Books
```bash
curl http://localhost:8082/books
```

#### Get All Categories
```bash
curl http://localhost:8082/categories
```

#### Get Book by ID
```bash
curl http://localhost:8082/books/20000000-0000-0000-0000-000000000001
```

#### Search Books
```bash
curl "http://localhost:8082/books/search?keyword=dune"
```

### 2. Authentication

#### Login
```bash
curl -X POST http://localhost:8082/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "password": "password123"
  }'
```

**Save the token from the response!**

### 3. Protected Endpoints (Require Authentication)

Replace `YOUR_TOKEN_HERE` with the actual token from login response.

#### Get User Profile
```bash
curl http://localhost:8082/users/profile \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

#### Get User's Orders
```bash
curl http://localhost:8082/orders \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

#### Get User's Cart
```bash
curl http://localhost:8082/cart \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

#### Get User's Addresses
```bash
curl http://localhost:8082/addresses \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

## 🎯 Sample Data Overview

### Books Available
1. **Dune** by Frank Herbert - $24.99 (Science Fiction)
2. **The Martian** by Andy Weir - $19.99 (Science Fiction)
3. **Foundation** by Isaac Asimov - $18.99 (Science Fiction)
4. **The Girl with the Dragon Tattoo** by Stieg Larsson - $22.99 (Mystery)
5. **Gone Girl** by Gillian Flynn - $21.99 (Mystery)
6. **Pride and Prejudice** by Jane Austen - $15.99 (Romance)
7. **The Notebook** by Nicholas Sparks - $17.99 (Romance)
8. **Steve Jobs** by Walter Isaacson - $29.99 (Biography)
9. **Becoming** by Michelle Obama - $32.99 (Biography)
10. **Atomic Habits** by James Clear - $26.99 (Self-Help)
11. **The 7 Habits of Highly Effective People** by Stephen R. Covey - $24.99 (Self-Help)
12. **Clean Code** by Robert C. Martin - $49.99 (Technology)
13. **Design Patterns** by Gang of Four - $54.99 (Technology)

### Categories
- **Fiction**
  - Science Fiction
  - Mystery
  - Romance
- **Non-Fiction**
  - Biography
  - Self-Help
  - Technology

### Sample Orders
- **ORD-2024-001** - Delivered (John Doe)
- **ORD-2024-002** - Shipped (Jane Smith)
- **ORD-2024-003** - Processing (Bob Wilson)
- **ORD-2024-004** - Pending (Alice Brown)

## 🔧 Using Swagger UI

1. Open http://localhost:8082/swagger-ui/index.html
2. Click **"Authorize"** button (top right)
3. Login first using `/auth/login` endpoint
4. Copy the token from response
5. Enter in Authorize dialog: `Bearer YOUR_TOKEN_HERE`
6. Click **"Authorize"**
7. Now you can test all endpoints interactively!

## 📝 Using Postman

1. Import the collection: `testing/Bookstore_API.postman_collection.json`
2. The collection has 30+ pre-configured requests
3. Start with the "Auth" folder to login
4. Token is automatically saved and used in other requests
5. Test all endpoints easily!

## 🐛 Troubleshooting

### 403 Forbidden Error
- **Cause:** Missing or invalid JWT token
- **Solution:** Login first and include token in Authorization header

### 401 Unauthorized Error
- **Cause:** Invalid credentials
- **Solution:** Use correct email/password (all users: `password123`)

### Application Not Running
```bash
# Check if running
lsof -ti:8082

# Start application
cd ecommerce-bookstore-backend
mvn spring-boot:run
```

### Database Connection Issues
```bash
# Check PostgreSQL is running
brew services list | grep postgresql

# Start PostgreSQL
brew services start postgresql@14
```

## 📂 Important Files

- **Dummy Data Script:** `database/seed/insert_dummy_data_corrected.sql`
- **API Documentation:** `testing/API_TESTING_GUIDE.md`
- **Postman Collection:** `testing/Bookstore_API.postman_collection.json`
- **403 Troubleshooting:** `testing/403_TROUBLESHOOTING_GUIDE.md`

## 🎉 You're All Set!

The application is fully functional with:
- ✅ Authentication working
- ✅ 13 books ready to browse
- ✅ 6 test users with orders and carts
- ✅ All CRUD operations available
- ✅ Comprehensive API documentation

**Happy Testing! 🚀**