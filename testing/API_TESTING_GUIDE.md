# API Testing Guide

## Overview

This guide provides comprehensive instructions for testing the eCommerce Bookstore APIs using Swagger UI, Postman, and curl commands.

## Quick Access

- **Application URL**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **API Docs JSON**: http://localhost:8080/v3/api-docs

## Available Controllers

1. **AuthController** - `/api/auth/**` (Public)
2. **BookController** - `/api/books/**` (Public for GET)
3. **CategoryController** - `/api/categories/**` (Public)
4. **CartController** - `/api/cart/**` (Authenticated)
5. **OrderController** - `/api/orders/**` (Authenticated)
6. **ReviewController** - `/api/reviews/**` (Mixed)
7. **UserController** - `/api/users/**` (Authenticated)

## Testing with Swagger UI

### Step 1: Access Swagger UI
```
Open browser: http://localhost:8080/swagger-ui/index.html
```

### Step 2: Test Public Endpoints (No Authentication Required)

#### Get All Categories
```
GET /api/categories
Click "Try it out" → "Execute"
```

#### Get All Books
```
GET /api/books
Click "Try it out" → "Execute"
```

### Step 3: Register a New User
```
POST /api/auth/register
Click "Try it out"
Request Body:
{
  "email": "test@example.com",
  "password": "Test123!@#",
  "firstName": "John",
  "lastName": "Doe",
  "phone": "1234567890"
}
Click "Execute"
```

### Step 4: Login
```
POST /api/auth/login
Request Body:
{
  "email": "test@example.com",
  "password": "Test123!@#"
}
Copy the JWT token from response
```

### Step 5: Authorize in Swagger
```
1. Click "Authorize" button at top
2. Enter: Bearer YOUR_JWT_TOKEN
3. Click "Authorize"
4. Now you can test authenticated endpoints
```

## Testing with curl

### 1. Public Endpoints (No Auth Required)

#### Get All Categories
```bash
curl -X GET http://localhost:8080/api/categories \
  -H "Content-Type: application/json" | jq '.'
```

#### Get All Books
```bash
curl -X GET http://localhost:8080/api/books \
  -H "Content-Type: application/json" | jq '.'
```

#### Search Books
```bash
curl -X GET "http://localhost:8080/api/books/search?keyword=java&page=0&size=10" \
  -H "Content-Type: application/json" | jq '.'
```

#### Get Category by Slug
```bash
curl -X GET http://localhost:8080/api/categories/fiction \
  -H "Content-Type: application/json" | jq '.'
```

### 2. Authentication Endpoints

#### Register New User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "password": "SecurePass123!",
    "firstName": "John",
    "lastName": "Doe",
    "phone": "1234567890"
  }' | jq '.'
```

#### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "password": "SecurePass123!"
  }' | jq '.'
```

**Save the token from response:**
```bash
export TOKEN="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### 3. Authenticated Endpoints

#### Get User Profile
```bash
curl -X GET http://localhost:8080/api/users/profile \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" | jq '.'
```

#### Update Profile
```bash
curl -X PUT http://localhost:8080/api/users/profile \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Smith",
    "phone": "9876543210"
  }' | jq '.'
```

#### Add Address
```bash
curl -X POST http://localhost:8080/api/users/addresses \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "addressType": "SHIPPING",
    "fullName": "John Doe",
    "phone": "1234567890",
    "addressLine1": "123 Main St",
    "addressLine2": "Apt 4B",
    "city": "New York",
    "state": "NY",
    "postalCode": "10001",
    "country": "USA",
    "isDefault": true
  }' | jq '.'
```

#### Get Cart
```bash
curl -X GET http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" | jq '.'
```

#### Add Item to Cart
```bash
curl -X POST http://localhost:8080/api/cart/items \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "bookId": "BOOK_UUID_HERE",
    "quantity": 2
  }' | jq '.'
```

#### Create Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "shippingAddressId": 1,
    "billingAddressId": 1,
    "paymentMethod": "CREDIT_CARD",
    "notes": "Please deliver before 5 PM"
  }' | jq '.'
```

#### Get User Orders
```bash
curl -X GET http://localhost:8080/api/orders \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" | jq '.'
```

### 4. Review Endpoints

#### Get Book Reviews
```bash
curl -X GET http://localhost:8080/api/reviews/book/BOOK_UUID \
  -H "Content-Type: application/json" | jq '.'
```

#### Create Review (Authenticated)
```bash
curl -X POST http://localhost:8080/api/reviews \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "bookId": "BOOK_UUID_HERE",
    "rating": 5,
    "title": "Excellent Book!",
    "comment": "This book exceeded my expectations. Highly recommended!"
  }' | jq '.'
```

## Sample Test Data

### Create Categories (Admin Required)
```bash
# Fiction
curl -X POST http://localhost:8080/api/admin/categories \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Fiction",
    "slug": "fiction",
    "description": "Fictional literature and novels",
    "isActive": true,
    "displayOrder": 1
  }'

# Non-Fiction
curl -X POST http://localhost:8080/api/admin/categories \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Non-Fiction",
    "slug": "non-fiction",
    "description": "Educational and informative books",
    "isActive": true,
    "displayOrder": 2
  }'

# Technology
curl -X POST http://localhost:8080/api/admin/categories \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Technology",
    "slug": "technology",
    "description": "Programming, software, and tech books",
    "isActive": true,
    "displayOrder": 3
  }'
```

### Create Books (Admin Required)
```bash
# Book 1: Clean Code
curl -X POST http://localhost:8080/api/admin/books \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-0132350884",
    "title": "Clean Code: A Handbook of Agile Software Craftsmanship",
    "subtitle": "A Handbook of Agile Software Craftsmanship",
    "description": "Even bad code can function. But if code isn't clean, it can bring a development organization to its knees.",
    "authors": ["Robert C. Martin"],
    "categoryId": 3,
    "price": 42.99,
    "discountPercentage": 10.00,
    "stockQuantity": 50,
    "publisher": "Prentice Hall",
    "language": "English",
    "pages": 464,
    "format": "Paperback",
    "isActive": true,
    "isFeatured": true
  }'

# Book 2: The Pragmatic Programmer
curl -X POST http://localhost:8080/api/admin/books \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-0135957059",
    "title": "The Pragmatic Programmer: Your Journey To Mastery",
    "description": "The Pragmatic Programmer is one of those rare tech books you'll read, re-read, and read again over the years.",
    "authors": ["David Thomas", "Andrew Hunt"],
    "categoryId": 3,
    "price": 49.99,
    "discountPercentage": 15.00,
    "stockQuantity": 30,
    "publisher": "Addison-Wesley Professional",
    "language": "English",
    "pages": 352,
    "format": "Paperback",
    "isActive": true,
    "isFeatured": true
  }'
```

## Testing Workflow

### Complete User Journey Test

```bash
# 1. Register User
REGISTER_RESPONSE=$(curl -s -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "testuser@example.com",
    "password": "Test123!@#",
    "firstName": "Test",
    "lastName": "User",
    "phone": "1234567890"
  }')
echo "Registration: $REGISTER_RESPONSE"

# 2. Login
LOGIN_RESPONSE=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "testuser@example.com",
    "password": "Test123!@#"
  }')
TOKEN=$(echo $LOGIN_RESPONSE | jq -r '.data.token')
echo "Token: $TOKEN"

# 3. Get Profile
curl -s -X GET http://localhost:8080/api/users/profile \
  -H "Authorization: Bearer $TOKEN" | jq '.'

# 4. Browse Categories
curl -s -X GET http://localhost:8080/api/categories | jq '.'

# 5. Browse Books
curl -s -X GET http://localhost:8080/api/books | jq '.'

# 6. Add Address
curl -s -X POST http://localhost:8080/api/users/addresses \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "addressType": "BOTH",
    "fullName": "Test User",
    "phone": "1234567890",
    "addressLine1": "123 Test St",
    "city": "Test City",
    "state": "TS",
    "postalCode": "12345",
    "country": "USA",
    "isDefault": true
  }' | jq '.'

# 7. Get Cart (should be empty initially)
curl -s -X GET http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN" | jq '.'
```

## Postman Collection

### Import Steps
1. Open Postman
2. Click "Import"
3. Select "Raw text"
4. Paste the JSON below
5. Click "Import"

### Collection JSON
```json
{
  "info": {
    "name": "eCommerce Bookstore API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "variable": [
    {
      "key": "baseUrl",
      "value": "http://localhost:8080",
      "type": "string"
    },
    {
      "key": "token",
      "value": "",
      "type": "string"
    }
  ],
  "item": [
    {
      "name": "Auth",
      "item": [
        {
          "name": "Register",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"email\": \"test@example.com\",\n  \"password\": \"Test123!@#\",\n  \"firstName\": \"John\",\n  \"lastName\": \"Doe\",\n  \"phone\": \"1234567890\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/auth/register",
              "host": ["{{baseUrl}}"],
              "path": ["api", "auth", "register"]
            }
          }
        },
        {
          "name": "Login",
          "event": [
            {
              "listen": "test",
              "script": {
                "exec": [
                  "var jsonData = pm.response.json();",
                  "if (jsonData.data && jsonData.data.token) {",
                  "    pm.collectionVariables.set(\"token\", jsonData.data.token);",
                  "}"
                ]
              }
            }
          ],
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"email\": \"test@example.com\",\n  \"password\": \"Test123!@#\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/auth/login",
              "host": ["{{baseUrl}}"],
              "path": ["api", "auth", "login"]
            }
          }
        }
      ]
    },
    {
      "name": "Categories",
      "item": [
        {
          "name": "Get All Categories",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/categories",
              "host": ["{{baseUrl}}"],
              "path": ["api", "categories"]
            }
          }
        },
        {
          "name": "Get Category by Slug",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/categories/fiction",
              "host": ["{{baseUrl}}"],
              "path": ["api", "categories", "fiction"]
            }
          }
        }
      ]
    },
    {
      "name": "Books",
      "item": [
        {
          "name": "Get All Books",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/books?page=0&size=10",
              "host": ["{{baseUrl}}"],
              "path": ["api", "books"],
              "query": [
                {
                  "key": "page",
                  "value": "0"
                },
                {
                  "key": "size",
                  "value": "10"
                }
              ]
            }
          }
        },
        {
          "name": "Search Books",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/books/search?keyword=java&page=0&size=10",
              "host": ["{{baseUrl}}"],
              "path": ["api", "books", "search"],
              "query": [
                {
                  "key": "keyword",
                  "value": "java"
                },
                {
                  "key": "page",
                  "value": "0"
                },
                {
                  "key": "size",
                  "value": "10"
                }
              ]
            }
          }
        }
      ]
    },
    {
      "name": "User",
      "item": [
        {
          "name": "Get Profile",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{token}}"
              }
            ],
            "url": {
              "raw": "{{baseUrl}}/api/users/profile",
              "host": ["{{baseUrl}}"],
              "path": ["api", "users", "profile"]
            }
          }
        },
        {
          "name": "Update Profile",
          "request": {
            "method": "PUT",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{token}}"
              },
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"firstName\": \"John\",\n  \"lastName\": \"Smith\",\n  \"phone\": \"9876543210\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/users/profile",
              "host": ["{{baseUrl}}"],
              "path": ["api", "users", "profile"]
            }
          }
        },
        {
          "name": "Add Address",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{token}}"
              },
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"addressType\": \"SHIPPING\",\n  \"fullName\": \"John Doe\",\n  \"phone\": \"1234567890\",\n  \"addressLine1\": \"123 Main St\",\n  \"addressLine2\": \"Apt 4B\",\n  \"city\": \"New York\",\n  \"state\": \"NY\",\n  \"postalCode\": \"10001\",\n  \"country\": \"USA\",\n  \"isDefault\": true\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/users/addresses",
              "host": ["{{baseUrl}}"],
              "path": ["api", "users", "addresses"]
            }
          }
        }
      ]
    },
    {
      "name": "Cart",
      "item": [
        {
          "name": "Get Cart",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{token}}"
              }
            ],
            "url": {
              "raw": "{{baseUrl}}/api/cart",
              "host": ["{{baseUrl}}"],
              "path": ["api", "cart"]
            }
          }
        },
        {
          "name": "Add Item to Cart",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{token}}"
              },
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"bookId\": \"BOOK_UUID_HERE\",\n  \"quantity\": 2\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/cart/items",
              "host": ["{{baseUrl}}"],
              "path": ["api", "cart", "items"]
            }
          }
        }
      ]
    },
    {
      "name": "Orders",
      "item": [
        {
          "name": "Get Orders",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{token}}"
              }
            ],
            "url": {
              "raw": "{{baseUrl}}/api/orders",
              "host": ["{{baseUrl}}"],
              "path": ["api", "orders"]
            }
          }
        },
        {
          "name": "Create Order",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{token}}"
              },
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"shippingAddressId\": 1,\n  \"billingAddressId\": 1,\n  \"paymentMethod\": \"CREDIT_CARD\",\n  \"notes\": \"Please deliver before 5 PM\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/orders",
              "host": ["{{baseUrl}}"],
              "path": ["api", "orders"]
            }
          }
        }
      ]
    }
  ]
}
```

## Common Issues and Solutions

### 1. 401 Unauthorized
**Problem**: Token expired or invalid  
**Solution**: Login again to get a new token

### 2. 403 Forbidden
**Problem**: Insufficient permissions  
**Solution**: Ensure you're using the correct role (ADMIN for admin endpoints)

### 3. 404 Not Found
**Problem**: Resource doesn't exist  
**Solution**: Check if the ID/UUID is correct and the resource exists

### 4. 400 Bad Request
**Problem**: Invalid request data  
**Solution**: Check request body format and required fields

### 5. Empty Response
**Problem**: Database is empty  
**Solution**: Create sample data using admin endpoints

## Next Steps

1. ✅ Access Swagger UI
2. ✅ Test public endpoints (categories, books)
3. ✅ Register a new user
4. ✅ Login and get JWT token
5. ✅ Test authenticated endpoints
6. ✅ Create sample data (categories, books)
7. ✅ Test complete user journey
8. ✅ Import Postman collection

## Support

For issues or questions:
- Check application logs
- Review API documentation
- Consult the main project README