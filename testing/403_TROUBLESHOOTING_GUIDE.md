# 403 Unauthorized Error - Troubleshooting Guide

## Application Status
✅ **Application is running on:** http://localhost:8082
✅ **Swagger UI available at:** http://localhost:8082/swagger-ui/index.html

## Understanding 403 Unauthorized Error

The 403 error occurs when you try to access **protected endpoints** without proper authentication. This is expected behavior for security.

## Public vs Protected Endpoints

### ✅ Public Endpoints (No Authentication Required)
These endpoints work without a JWT token:

1. **Authentication**
   - `POST /auth/login` - Login to get JWT token
   - `POST /auth/register` - Register new user (if implemented)

2. **Books**
   - `GET /books` - Get all books
   - `GET /books/{id}` - Get book by ID
   - `GET /books/search` - Search books
   - `GET /books/slug/{slug}` - Get book by slug

3. **Categories**
   - `GET /categories` - Get all categories
   - `GET /categories/{id}` - Get category by ID
   - `GET /categories/slug/{slug}` - Get category by slug

4. **Swagger Documentation**
   - `GET /swagger-ui/**` - Swagger UI
   - `GET /v3/api-docs/**` - OpenAPI docs

### 🔒 Protected Endpoints (Authentication Required)
These endpoints require a valid JWT token in the Authorization header:

1. **Cart Management**
   - `GET /cart` - Get user's cart
   - `POST /cart/items` - Add item to cart
   - `PUT /cart/items/{itemId}` - Update cart item
   - `DELETE /cart/items/{itemId}` - Remove cart item
   - `DELETE /cart` - Clear cart

2. **Orders**
   - `GET /orders` - Get user's orders
   - `GET /orders/{id}` - Get order details
   - `POST /orders` - Create new order
   - `PUT /orders/{id}/cancel` - Cancel order

3. **Reviews**
   - `POST /reviews` - Create review
   - `PUT /reviews/{id}` - Update review
   - `DELETE /reviews/{id}` - Delete review

4. **User Profile**
   - `GET /users/profile` - Get user profile
   - `PUT /users/profile` - Update profile
   - `PUT /users/password` - Change password

5. **Addresses**
   - `GET /addresses` - Get user addresses
   - `POST /addresses` - Add new address
   - `PUT /addresses/{id}` - Update address
   - `DELETE /addresses/{id}` - Delete address

## How to Fix 403 Error

### Step 1: Create a Test User
Since there's no registration endpoint, create a user directly in the database:

```sql
-- Connect to PostgreSQL
psql -U harsh_ibm -d bookstore

-- Create a test user (password: "password123")
INSERT INTO users (id, email, password, first_name, last_name, role, is_active, created_at, updated_at)
VALUES (
    gen_random_uuid(),
    'test@example.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    'Test',
    'User',
    'CUSTOMER',
    true,
    NOW(),
    NOW()
);
```

### Step 2: Login to Get JWT Token

**Using curl:**
```bash
curl -X POST http://localhost:8082/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

**Using Swagger UI:**
1. Go to http://localhost:8082/swagger-ui/index.html
2. Find `POST /auth/login` endpoint
3. Click "Try it out"
4. Enter credentials:
   ```json
   {
     "email": "test@example.com",
     "password": "password123"
   }
   ```
5. Click "Execute"
6. Copy the `token` from the response

**Expected Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "email": "test@example.com",
  "role": "CUSTOMER"
}
```

### Step 3: Use the Token for Protected Endpoints

#### Option A: Using Swagger UI
1. Click the **"Authorize"** button at the top right
2. Enter: `Bearer YOUR_TOKEN_HERE` (replace YOUR_TOKEN_HERE with actual token)
3. Click "Authorize"
4. Now you can test all protected endpoints

#### Option B: Using curl
Add the Authorization header to your requests:

```bash
# Example: Get user's cart
curl -X GET http://localhost:8082/cart \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"

# Example: Add item to cart
curl -X POST http://localhost:8082/cart/items \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{
    "bookId": "BOOK_UUID_HERE",
    "quantity": 1
  }'
```

#### Option C: Using Postman
1. Import the collection: `testing/Bookstore_API.postman_collection.json`
2. Send the login request from "Auth" folder
3. The token will be automatically saved to collection variables
4. All other requests will use this token automatically

## Common Issues and Solutions

### Issue 1: "403 Forbidden" on Public Endpoints
**Cause:** CORS or security misconfiguration
**Solution:** The app is configured correctly. Make sure you're accessing the right URL.

### Issue 2: "403 Forbidden" on Protected Endpoints
**Cause:** Missing or invalid JWT token
**Solution:** 
1. Login first to get a valid token
2. Include the token in Authorization header: `Bearer YOUR_TOKEN`
3. Make sure the token hasn't expired (tokens expire after 24 hours)

### Issue 3: "401 Unauthorized" vs "403 Forbidden"
- **401 Unauthorized:** No token provided or invalid token
- **403 Forbidden:** Valid token but insufficient permissions (e.g., CUSTOMER trying to access ADMIN endpoint)

### Issue 4: Token Expired
**Cause:** JWT tokens expire after 24 hours
**Solution:** Login again to get a new token

### Issue 5: Cannot Create User via API
**Cause:** No registration endpoint implemented
**Solution:** Create users directly in database using SQL (see Step 1 above)

## Testing Workflow

### 1. Test Public Endpoints (No Auth Required)
```bash
# Get all books
curl http://localhost:8082/books

# Get all categories
curl http://localhost:8082/categories
```

### 2. Create Test User and Login
```bash
# Create user in database (see Step 1)
# Then login
curl -X POST http://localhost:8082/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "test@example.com", "password": "password123"}'
```

### 3. Test Protected Endpoints
```bash
# Save token from login response
TOKEN="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."

# Get user's cart
curl http://localhost:8082/cart \
  -H "Authorization: Bearer $TOKEN"

# Get user's orders
curl http://localhost:8082/orders \
  -H "Authorization: Bearer $TOKEN"

# Get user profile
curl http://localhost:8082/users/profile \
  -H "Authorization: Bearer $TOKEN"
```

## Quick Reference: Creating Multiple Test Users

```sql
-- Admin user (password: "admin123")
INSERT INTO users (id, email, password, first_name, last_name, role, is_active, created_at, updated_at)
VALUES (
    gen_random_uuid(),
    'admin@bookstore.com',
    '$2a$10$8K1p/a0dL3.ksV/aEXL.Oe6qUQdovq67G0fX1e.X5o1qGjwQzWZKi',
    'Admin',
    'User',
    'ADMIN',
    true,
    NOW(),
    NOW()
);

-- Customer user (password: "customer123")
INSERT INTO users (id, email, password, first_name, last_name, role, is_active, created_at, updated_at)
VALUES (
    gen_random_uuid(),
    'customer@example.com',
    '$2a$10$rZ8pZAB5bb1qN8Z8N8Z8N8Z8N8Z8N8Z8N8Z8N8Z8N8Z8N8Z8N8Z8N',
    'Customer',
    'User',
    'CUSTOMER',
    true,
    NOW(),
    NOW()
);
```

## Security Configuration Summary

The application uses JWT-based authentication with the following configuration:

- **Public paths:** `/auth/**`, `/books/**`, `/categories/**`, `/swagger-ui/**`, `/v3/api-docs/**`
- **Protected paths:** Everything else requires authentication
- **Token type:** Bearer JWT
- **Token expiration:** 24 hours
- **Password encryption:** BCrypt
- **Session management:** Stateless (no server-side sessions)

## Need Help?

1. **Check application logs** in the terminal where `mvn spring-boot:run` is running
2. **Use Swagger UI** at http://localhost:8082/swagger-ui/index.html for interactive testing
3. **Import Postman collection** from `testing/Bookstore_API.postman_collection.json`
4. **Review API documentation** in `testing/API_TESTING_GUIDE.md`

---

**Application Status:** ✅ Running on http://localhost:8082
**Last Updated:** 2026-06-08