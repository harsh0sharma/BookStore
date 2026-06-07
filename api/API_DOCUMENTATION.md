# eCommerce Bookstore API Documentation

## Overview

This document provides comprehensive information about the eCommerce Bookstore RESTful API. The API is designed following OpenAPI 3.0 specification and provides endpoints for all core bookstore operations.

## 📋 Table of Contents

- [Getting Started](#getting-started)
- [Authentication](#authentication)
- [API Endpoints](#api-endpoints)
- [Request/Response Format](#requestresponse-format)
- [Error Handling](#error-handling)
- [Rate Limiting](#rate-limiting)
- [Examples](#examples)

## 🚀 Getting Started

### Base URLs

- **Production:** `https://api.bookstore.com/v1`
- **Staging:** `https://staging-api.bookstore.com/v1`
- **Development:** `http://localhost:3000/v1`

### OpenAPI Specification

The complete API specification is available in `openapi.yaml`. You can:

1. **View in Swagger UI:**
   ```bash
   # Using Docker
   docker run -p 8080:8080 -e SWAGGER_JSON=/openapi.yaml -v $(pwd)/openapi.yaml:/openapi.yaml swaggerapi/swagger-ui
   ```
   Then open: http://localhost:8080

2. **View in Redoc:**
   ```bash
   npx @redocly/cli preview-docs openapi.yaml
   ```

3. **Generate Client SDKs:**
   ```bash
   # JavaScript/TypeScript
   npx @openapitools/openapi-generator-cli generate -i openapi.yaml -g typescript-axios -o ./sdk/typescript
   
   # Python
   npx @openapitools/openapi-generator-cli generate -i openapi.yaml -g python -o ./sdk/python
   
   # Java
   npx @openapitools/openapi-generator-cli generate -i openapi.yaml -g java -o ./sdk/java
   ```

## 🔐 Authentication

### Login

Most endpoints require authentication using JWT (JSON Web Token).

**Endpoint:** `POST /auth/login`

**Request:**
```json
{
  "email": "john.doe@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "user": {
      "id": "550e8400-e29b-41d4-a716-446655440000",
      "email": "john.doe@example.com",
      "firstName": "John",
      "lastName": "Doe",
      "role": "customer"
    },
    "expiresIn": 86400
  }
}
```

### Using the Token

Include the token in the Authorization header for protected endpoints:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## 📚 API Endpoints

### Authentication

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/auth/login` | User login | No |

### Books

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/books` | Get all books with filters | No |
| GET | `/books/{bookId}` | Get book by ID | No |
| GET | `/books/search` | Search books | No |

### Categories

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/categories` | Get all categories | No |

### Cart

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/cart` | View cart | Yes |
| POST | `/cart/items` | Add item to cart | Yes |
| PATCH | `/cart/items/{itemId}` | Update item quantity | Yes |
| DELETE | `/cart/items/{itemId}` | Remove item from cart | Yes |

### Orders

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/orders` | Create order | Yes |
| GET | `/orders` | Get order history | Yes |
| GET | `/orders/{orderId}` | Get order details | Yes |
| POST | `/orders/{orderId}/buy-again` | Buy again | Yes |

### Payments

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/payments` | Make payment | Yes |
| GET | `/payments/{paymentId}` | Get payment details | Yes |

### Recommendations

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/recommendations` | Get recommended books | Yes |

## 📝 Request/Response Format

### Standard Response Format

All API responses follow this structure:

**Success Response:**
```json
{
  "success": true,
  "data": {
    // Response data here
  },
  "message": "Optional success message"
}
```

**Error Response:**
```json
{
  "success": false,
  "error": {
    "code": "ERROR_CODE",
    "message": "Human-readable error message",
    "details": [
      {
        "field": "fieldName",
        "message": "Field-specific error"
      }
    ]
  }
}
```

### Pagination

Paginated endpoints return data in this format:

```json
{
  "success": true,
  "data": {
    "items": [...],
    "pagination": {
      "currentPage": 1,
      "totalPages": 10,
      "totalItems": 200,
      "itemsPerPage": 20,
      "hasNextPage": true,
      "hasPreviousPage": false
    }
  }
}
```

## ⚠️ Error Handling

### HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | Success |
| 201 | Created |
| 400 | Bad Request - Invalid input |
| 401 | Unauthorized - Authentication required |
| 402 | Payment Required - Payment failed |
| 403 | Forbidden - Insufficient permissions |
| 404 | Not Found - Resource doesn't exist |
| 409 | Conflict - Resource already exists |
| 422 | Unprocessable Entity - Validation error |
| 429 | Too Many Requests - Rate limit exceeded |
| 500 | Internal Server Error |
| 503 | Service Unavailable |

### Error Codes

| Code | Description |
|------|-------------|
| `VALIDATION_ERROR` | Input validation failed |
| `UNAUTHORIZED` | Authentication token missing or invalid |
| `FORBIDDEN` | User doesn't have permission |
| `NOT_FOUND` | Resource not found |
| `ALREADY_EXISTS` | Resource already exists |
| `PAYMENT_FAILED` | Payment processing failed |
| `INSUFFICIENT_STOCK` | Not enough items in stock |
| `CART_EMPTY` | Cannot checkout with empty cart |
| `INTERNAL_ERROR` | Server error |

## 🚦 Rate Limiting

API requests are rate-limited to ensure fair usage:

- **Authenticated users:** 1000 requests per hour
- **Unauthenticated users:** 100 requests per hour

Rate limit headers are included in responses:
```
X-RateLimit-Limit: 1000
X-RateLimit-Remaining: 999
X-RateLimit-Reset: 1609459200
```

## 💡 Examples

### Example 1: Browse Books

**Request:**
```bash
curl -X GET "https://api.bookstore.com/v1/books?category=fiction&page=1&limit=10&sortBy=rating&sortOrder=desc"
```

**Response:**
```json
{
  "success": true,
  "data": {
    "books": [
      {
        "id": "550e8400-e29b-41d4-a716-446655440000",
        "isbn": "9780439708180",
        "title": "Harry Potter and the Sorcerer's Stone",
        "authors": ["J.K. Rowling"],
        "categoryName": "Fiction",
        "price": 24.99,
        "discountPercentage": 10,
        "finalPrice": 22.49,
        "averageRating": 4.8,
        "totalReviews": 1250,
        "stockQuantity": 150
      }
    ],
    "pagination": {
      "currentPage": 1,
      "totalPages": 5,
      "totalItems": 50,
      "itemsPerPage": 10,
      "hasNextPage": true,
      "hasPreviousPage": false
    }
  }
}
```

### Example 2: Search Books

**Request:**
```bash
curl -X GET "https://api.bookstore.com/v1/books/search?q=harry+potter&limit=5"
```

**Response:**
```json
{
  "success": true,
  "data": {
    "books": [
      {
        "id": "550e8400-e29b-41d4-a716-446655440000",
        "title": "Harry Potter and the Sorcerer's Stone",
        "authors": ["J.K. Rowling"],
        "price": 24.99,
        "finalPrice": 22.49,
        "averageRating": 4.8
      }
    ],
    "pagination": {
      "currentPage": 1,
      "totalPages": 1,
      "totalItems": 1,
      "itemsPerPage": 5
    },
    "query": "harry potter"
  }
}
```

### Example 3: Add to Cart

**Request:**
```bash
curl -X POST "https://api.bookstore.com/v1/cart/items" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "bookId": "550e8400-e29b-41d4-a716-446655440000",
    "quantity": 2
  }'
```

**Response:**
```json
{
  "success": true,
  "data": {
    "id": 1,
    "cartId": "650e8400-e29b-41d4-a716-446655440000",
    "book": {
      "id": "550e8400-e29b-41d4-a716-446655440000",
      "title": "Harry Potter and the Sorcerer's Stone",
      "price": 24.99
    },
    "quantity": 2,
    "unitPrice": 24.99,
    "totalPrice": 49.98
  },
  "message": "Item added to cart successfully"
}
```

### Example 4: Create Order

**Request:**
```bash
curl -X POST "https://api.bookstore.com/v1/orders" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "shippingAddressId": 1,
    "billingAddressId": 1,
    "notes": "Please deliver between 9 AM - 5 PM"
  }'
```

**Response:**
```json
{
  "success": true,
  "data": {
    "id": "750e8400-e29b-41d4-a716-446655440000",
    "orderNumber": "ORD-20240115-000123",
    "status": "pending",
    "subtotal": 49.98,
    "discountAmount": 2.50,
    "taxAmount": 4.00,
    "shippingCost": 5.00,
    "totalAmount": 56.48,
    "createdAt": "2024-01-15T10:30:00Z"
  },
  "message": "Order placed successfully"
}
```

### Example 5: Make Payment

**Request:**
```bash
curl -X POST "https://api.bookstore.com/v1/payments" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": "750e8400-e29b-41d4-a716-446655440000",
    "paymentMethod": "credit_card",
    "amount": 56.48,
    "paymentDetails": {
      "cardNumber": "4111111111111111",
      "cardHolderName": "John Doe",
      "expiryMonth": 12,
      "expiryYear": 2025,
      "cvv": "123"
    }
  }'
```

**Response:**
```json
{
  "success": true,
  "data": {
    "id": "850e8400-e29b-41d4-a716-446655440000",
    "orderId": "750e8400-e29b-41d4-a716-446655440000",
    "paymentMethod": "credit_card",
    "paymentStatus": "completed",
    "amount": 56.48,
    "transactionId": "TXN-123456",
    "paidAt": "2024-01-15T10:35:00Z"
  },
  "message": "Payment processed successfully"
}
```

### Example 6: Get Recommendations

**Request:**
```bash
curl -X GET "https://api.bookstore.com/v1/recommendations?limit=5" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

**Response:**
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "book": {
        "id": "550e8400-e29b-41d4-a716-446655440000",
        "title": "Foundation",
        "authors": ["Isaac Asimov"],
        "price": 16.99,
        "averageRating": 4.5
      },
      "recommendationScore": 0.92,
      "recommendationReason": "Based on your interest in Science Fiction",
      "basedOnBook": {
        "id": "450e8400-e29b-41d4-a716-446655440000",
        "title": "1984"
      }
    }
  ]
}
```

### Example 7: Buy Again

**Request:**
```bash
curl -X POST "https://api.bookstore.com/v1/orders/750e8400-e29b-41d4-a716-446655440000/buy-again" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

**Response:**
```json
{
  "success": true,
  "data": {
    "itemsAdded": 3,
    "cart": {
      "id": "650e8400-e29b-41d4-a716-446655440000",
      "totalItems": 3,
      "totalQuantity": 5,
      "subtotal": 89.97
    }
  },
  "message": "Items from order added to cart"
}
```

## 🔧 Testing

### Using cURL

All examples above use cURL. Replace `YOUR_TOKEN` with your actual JWT token.

### Using Postman

1. Import the OpenAPI specification into Postman
2. Set up environment variables for base URL and token
3. Use the pre-configured requests

### Using HTTPie

```bash
# Login
http POST https://api.bookstore.com/v1/auth/login email=john@example.com password=password123

# Get books
http GET https://api.bookstore.com/v1/books category==fiction

# Add to cart (with auth)
http POST https://api.bookstore.com/v1/cart/items \
  Authorization:"Bearer YOUR_TOKEN" \
  bookId=550e8400-e29b-41d4-a716-446655440000 \
  quantity:=2
```

## 📖 Additional Resources

- **OpenAPI Specification:** `openapi.yaml`
- **Database Schema:** `../database/schema/schema.sql`
- **Database Design:** `../database/docs/DATABASE_DESIGN.md`
- **ER Diagram:** `../database/diagrams/ER_DIAGRAM_DESCRIPTION.md`

## 🤝 Support

For API support or questions:
- Email: api-support@bookstore.com
- Documentation: https://docs.bookstore.com
- Status Page: https://status.bookstore.com

## 📝 Changelog

### Version 1.0.0 (2024-01-15)
- Initial API release
- All core endpoints implemented
- JWT authentication
- Comprehensive error handling
- Rate limiting
- Full OpenAPI 3.0 specification