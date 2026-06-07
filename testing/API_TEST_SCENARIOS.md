
invalid UUID | HTTP 400<br>Error: "VALIDATION_ERROR" | `invalid-uuid` |

#### Boundary Cases

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| ORD-B-008 | Get order with single item | User logged in, order has 1 item | 1. Send GET to order | HTTP 200<br>Order details returned | Valid order UUID |
| ORD-B-009 | Get order with maximum items | User logged in, order has 100 items | 1. Send GET to order | HTTP 200<br>All items returned | Valid order UUID |

### 5.4 POST /orders/{orderId}/buy-again - Buy Again

#### Positive Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| ORD-P-015 | Buy again from previous order | User logged in, completed order exists | 1. Send POST to `/orders/{orderId}/buy-again` | HTTP 200<br>Items added to cart<br>Message: "Items from order added to cart" | Valid order UUID |
| ORD-P-016 | Buy again with single item order | User logged in, order has 1 item | 1. Send POST to buy-again | HTTP 200<br>Item added to cart | Valid order UUID |
| ORD-P-017 | Buy again with multiple items | User logged in, order has 5+ items | 1. Send POST to buy-again | HTTP 200<br>All items added to cart | Valid order UUID |
| ORD-P-018 | Buy again when cart already has items | User logged in, cart has items, order exists | 1. Send POST to buy-again | HTTP 200<br>Items added to existing cart | Valid order UUID |

#### Negative Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| ORD-N-019 | Buy again without authentication | - | 1. Send POST without auth token | HTTP 401<br>Error: "UNAUTHORIZED" | No token |
| ORD-N-020 | Buy again from non-existent order | User logged in | 1. Send POST with invalid orderId | HTTP 404<br>Error: "NOT_FOUND" | Non-existent UUID |
| ORD-N-021 | Buy again from another user's order | User logged in | 1. Send POST to another user's order | HTTP 403 or 404<br>Error: "FORBIDDEN" | Another user's order UUID |
| ORD-N-022 | Buy again with out-of-stock items | User logged in, order has out-of-stock items | 1. Send POST to buy-again | HTTP 400<br>Error: "INSUFFICIENT_STOCK"<br>Message indicates which items unavailable | Valid order UUID |
| ORD-N-023 | Buy again with inactive books | User logged in, order has inactive books | 1. Send POST to buy-again | HTTP 400<br>Error: "Book no longer available" | Valid order UUID |

#### Boundary Cases

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| ORD-B-010 | Buy again from very old order | User logged in, order is 5 years old | 1. Send POST to buy-again | HTTP 200 or 400 if items unavailable | Old order UUID |
| ORD-B-011 | Buy again with maximum items | User logged in, order has 100 items | 1. Send POST to buy-again | HTTP 200<br>All available items added | Valid order UUID |

---

## 6. Payments APIs

### 6.1 POST /payments - Make Payment

#### Positive Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| PAY-P-001 | Make payment with credit card | User logged in, pending order exists | 1. Send POST with credit card details | HTTP 200<br>Payment completed<br>Returns payment details with transaction ID | `{"orderId": "valid-uuid", "paymentMethod": "credit_card", "amount": 56.48, "paymentDetails": {...}}` |
| PAY-P-002 | Make payment with debit card | User logged in, pending order exists | 1. Send POST with debit card details | HTTP 200<br>Payment completed | Debit card payment data |
| PAY-P-003 | Make payment with PayPal | User logged in, pending order exists | 1. Send POST with PayPal details | HTTP 200<br>Payment completed | PayPal payment data |
| PAY-P-004 | Make payment with exact amount | User logged in, order exists | 1. Send POST with exact order amount | HTTP 200<br>Payment completed | Exact amount matching order |
| PAY-P-005 | Make payment updates order status | User logged in, pending order exists | 1. Send POST to make payment<br>2. Check order status | HTTP 200<br>Order status updated to "paid" or "processing" | Valid payment data |

#### Negative Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| PAY-N-001 | Make payment without authentication | - | 1. Send POST without auth token | HTTP 401<br>Error: "UNAUTHORIZED" | No token |
| PAY-N-002 | Make payment for non-existent order | User logged in | 1. Send POST with invalid orderId | HTTP 404<br>Error: "NOT_FOUND"<br>Message: "Order not found" | Non-existent order UUID |
| PAY-N-003 | Make payment for another user's order | User logged in | 1. Send POST for another user's order | HTTP 403<br>Error: "FORBIDDEN" | Another user's order UUID |
| PAY-N-004 | Make payment with incorrect amount | User logged in, order exists | 1. Send POST with wrong amount | HTTP 400<br>Error: "VALIDATION_ERROR"<br>Message: "Amount does not match order total" | Wrong amount |
| PAY-N-005 | Make payment with amount less than order | User logged in, order exists | 1. Send POST with amount < order total | HTTP 400<br>Error: "VALIDATION_ERROR" | `{"amount": 10.00}` when order is $50 |
| PAY-N-006 | Make payment with amount more than order | User logged in, order exists | 1. Send POST with amount > order total | HTTP 400<br>Error: "VALIDATION_ERROR" | `{"amount": 100.00}` when order is $50 |
| PAY-N-007 | Make payment without orderId | User logged in | 1. Send POST without orderId | HTTP 400<br>Error: "VALIDATION_ERROR" | Missing orderId |
| PAY-N-008 | Make payment without paymentMethod | User logged in | 1. Send POST without paymentMethod | HTTP 400<br>Error: "VALIDATION_ERROR" | Missing paymentMethod |
| PAY-N-009 | Make payment without amount | User logged in | 1. Send POST without amount | HTTP 400<br>Error: "VALIDATION_ERROR" | Missing amount |
| PAY-N-010 | Make payment with invalid card number | User logged in, order exists | 1. Send POST with invalid card | HTTP 402<br>Error: "PAYMENT_FAILED"<br>Message: "Invalid card number" | Invalid card number |
| PAY-N-011 | Make payment with expired card | User logged in, order exists | 1. Send POST with expired card | HTTP 402<br>Error: "PAYMENT_FAILED"<br>Message: "Card expired" | Expired card details |
| PAY-N-012 | Make payment with insufficient funds | User logged in, order exists | 1. Send POST with card having insufficient funds | HTTP 402<br>Error: "PAYMENT_FAILED"<br>Message: "Insufficient funds" | Card with no funds |
| PAY-N-013 | Make payment for already paid order | User logged in, paid order exists | 1. Send POST for already paid order | HTTP 400<br>Error: "Order already paid" | Already paid order UUID |
| PAY-N-014 | Make payment with negative amount | User logged in | 1. Send POST with negative amount | HTTP 400<br>Error: "VALIDATION_ERROR" | `{"amount": -50.00}` |
| PAY-N-015 | Make payment with zero amount | User logged in | 1. Send POST with amount=0 | HTTP 400<br>Error: "VALIDATION_ERROR" | `{"amount": 0}` |
| PAY-N-016 | Make payment with invalid payment method | User logged in | 1. Send POST with invalid method | HTTP 400<br>Error: "VALIDATION_ERROR" | `{"paymentMethod": "invalid"}` |
| PAY-N-017 | Make payment without payment details | User logged in | 1. Send POST without paymentDetails | HTTP 400<br>Error: "VALIDATION_ERROR" | Missing paymentDetails |
| PAY-N-018 | Make payment with incomplete card details | User logged in | 1. Send POST with missing CVV | HTTP 400<br>Error: "VALIDATION_ERROR" | Incomplete card data |

#### Boundary Cases

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| PAY-B-001 | Make payment with minimum amount | User logged in, order with $0.01 exists | 1. Send POST with $0.01 | HTTP 200<br>Payment completed | `{"amount": 0.01}` |
| PAY-B-002 | Make payment with maximum amount | User logged in, high-value order exists | 1. Send POST with $999,999.99 | HTTP 200<br>Payment completed | `{"amount": 999999.99}` |
| PAY-B-003 | Make payment with decimal precision | User logged in, order exists | 1. Send POST with amount having many decimals | HTTP 200<br>Amount rounded to 2 decimals | `{"amount": 56.4789}` |
| PAY-B-004 | Make payment on expiry date | User logged in, order exists | 1. Send POST with card expiring today | HTTP 200 or 402 depending on policy | Card expiring today |

### 6.2 GET /payments/{paymentId} - Get Payment Details

#### Positive Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| PAY-P-006 | Get payment details by ID | User logged in, payment exists | 1. Send GET to `/payments/{paymentId}` | HTTP 200<br>Returns payment details | Valid payment UUID |
| PAY-P-007 | Get completed payment details | User logged in, completed payment exists | 1. Send GET to payment | HTTP 200<br>Status is "completed" | Completed payment UUID |
| PAY-P-008 | Get failed payment details | User logged in, failed payment exists | 1. Send GET to payment | HTTP 200<br>Status is "failed" | Failed payment UUID |

#### Negative Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| PAY-N-019 | Get payment without authentication | - | 1. Send GET without auth token | HTTP 401<br>Error: "UNAUTHORIZED" | No token |
| PAY-N-020 | Get non-existent payment | User logged in | 1. Send GET with invalid paymentId | HTTP 404<br>Error: "NOT_FOUND" | Non-existent UUID |
| PAY-N-021 | Get another user's payment | User logged in | 1. Send GET to another user's payment | HTTP 403 or 404<br>Error: "FORBIDDEN" | Another user's payment UUID |
| PAY-N-022 | Get payment with invalid UUID format | User logged in | 1. Send GET with invalid UUID | HTTP 400<br>Error: "VALIDATION_ERROR" | `invalid-uuid` |

#### Boundary Cases

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| PAY-B-005 | Get very old payment | User logged in, old payment exists | 1. Send GET to 5-year-old payment | HTTP 200<br>Payment details returned | Old payment UUID |

---

## 7. Recommendations APIs

### 7.1 GET /recommendations - Get Recommended Books

#### Positive Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| REC-P-001 | Get recommendations | User logged in, has order history | 1. Send GET to `/recommendations` | HTTP 200<br>Returns personalized recommendations | No parameters |
| REC-P-002 | Get recommendations with limit | User logged in | 1. Send GET with limit parameter | HTTP 200<br>Returns specified number of recommendations | `?limit=5` |
| REC-P-003 | Get recommendations with default limit | User logged in | 1. Send GET without limit | HTTP 200<br>Returns 10 recommendations (default) | No parameters |
| REC-P-004 | Get recommendations for new user | User logged in, no order history | 1. Send GET to recommendations | HTTP 200<br>Returns general popular recommendations | No parameters |
| REC-P-005 | Get recommendations based on purchases | User logged in, has purchased books | 1. Send GET to recommendations | HTTP 200<br>Recommendations based on purchase history | No parameters |
| REC-P-006 | Get recommendations with scores | User logged in | 1. Send GET to recommendations | HTTP 200<br>Each recommendation has score and reason | No parameters |

#### Negative Scenarios

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| REC-N-001 | Get recommendations without authentication | - | 1. Send GET without auth token | HTTP 401<br>Error: "UNAUTHORIZED" | No token |
| REC-N-002 | Get recommendations with invalid limit | User logged in | 1. Send GET with limit=0 | HTTP 400<br>Error: "VALIDATION_ERROR" | `?limit=0` |
| REC-N-003 | Get recommendations with negative limit | User logged in | 1. Send GET with limit=-1 | HTTP 400<br>Error: "VALIDATION_ERROR" | `?limit=-1` |
| REC-N-004 | Get recommendations with limit exceeding max | User logged in | 1. Send GET with limit=101 | HTTP 400<br>Error: "VALIDATION_ERROR" | `?limit=101` |
| REC-N-005 | Get recommendations with non-numeric limit | User logged in | 1. Send GET with limit=abc | HTTP 400<br>Error: "VALIDATION_ERROR" | `?limit=abc` |

#### Boundary Cases

| Test ID | Test Case | Preconditions | Test Steps | Expected Result | Test Data |
|---------|-----------|---------------|------------|-----------------|-----------|
| REC-B-001 | Get recommendations with limit=1 | User logged in | 1. Send GET with limit=1 | HTTP 200<br>Returns exactly 1 recommendation | `?limit=1` |
| REC-B-002 | Get recommendations with limit=100 | User logged in | 1. Send GET with limit=100 | HTTP 200<br>Returns up to 100 recommendations | `?limit=100` |
| REC-B-003 | Get recommendations when none available | User logged in, no recommendations | 1. Send GET to recommendations | HTTP 200<br>Returns empty array | No parameters |
| REC-B-004 | Get recommendations with fewer available than limit | User logged in, only 3 recommendations available | 1. Send GET with limit=10 | HTTP 200<br>Returns 3 recommendations | `?limit=10` |

---

## 8. Cross-Cutting Test Scenarios

### 8.1 Security Tests

| Test ID | Test Case | Test Steps | Expected Result |
|---------|-----------|------------|-----------------|
| SEC-001 | SQL Injection in all text inputs | Send requests with SQL injection payloads | All endpoints properly sanitize input, no SQL executed |
| SEC-002 | XSS in all text inputs | Send requests with XSS scripts | Scripts not executed, properly escaped |
| SEC-003 | CSRF protection | Attempt CSRF attack on state-changing endpoints | Requests rejected without proper CSRF token |
| SEC-004 | Rate limiting | Send 1000+ requests in 1 minute | Requests throttled after limit, HTTP 429 returned |
| SEC-005 | Token expiration | Use expired JWT token | HTTP 401, token expired message |
| SEC-006 | Token tampering | Modify JWT token payload | HTTP 401, invalid token |
| SEC-007 | Brute force login | Attempt 100 failed logins | Account locked or rate limited |
| SEC-008 | Authorization bypass | Access resources of other users | HTTP 403, access denied |
| SEC-009 | HTTPS enforcement | Send HTTP request to production | Redirect to HTTPS or reject |
| SEC-010 | Sensitive data exposure | Check all responses | No passwords, card details, or sensitive data exposed |

### 8.2 Performance Tests

| Test ID | Test Case | Test Steps | Expected Result |
|---------|-----------|------------|-----------------|
| PERF-001 | Response time for GET /books | Send 100 concurrent requests | Average response time < 200ms |
| PERF-002 | Response time for search | Send 100 concurrent search requests | Average response time < 500ms |
| PERF-003 | Large result set pagination | Request page with 100 items | Response time < 1s |
| PERF-004 | Concurrent cart operations | 50 users add items simultaneously | All operations complete successfully |
| PERF-005 | Order creation under load | 100 users create orders simultaneously | All orders created successfully |
| PERF-006 | Database connection pooling | Sustained load of 1000 req/min | No connection errors |
| PERF-007 | Memory usage under load | Run load test for 1 hour | Memory usage stable, no leaks |
| PERF-008 | API response size | Check all endpoint responses | Responses optimized, no unnecessary data |

### 8.3 Data Validation Tests

| Test ID | Test Case | Test Steps | Expected Result |
|---------|-----------|------------|-----------------|
| VAL-001 | Email format validation | Send invalid email formats | HTTP 400, validation error |
| VAL-002 | UUID format validation | Send invalid UUIDs | HTTP 400, validation error |
| VAL-003 | Date format validation | Send invalid date formats | HTTP 400, validation error |
| VAL-004 | Numeric range validation | Send out-of-range numbers | HTTP 400, validation error |
| VAL-005 | Required field validation | Omit required fields | HTTP 400, field-specific errors |
| VAL-006 | String length validation | Send strings exceeding max length | HTTP 400, validation error |
| VAL-007 | Enum validation | Send invalid enum values | HTTP 400, validation error |
| VAL-008 | Decimal precision validation | Send numbers with too many decimals | Rounded or rejected appropriately |

### 8.4 Error Handling Tests

| Test ID | Test Case | Test Steps | Expected Result |
|---------|-----------|------------|-----------------|
| ERR-001 | Malformed JSON | Send invalid JSON | HTTP 400, parse error message |
| ERR-002 | Missing Content-Type header | Send request without Content-Type | HTTP 400 or 415 |
| ERR-003 | Unsupported Content-Type | Send with Content-Type: text/plain | HTTP 415, unsupported media type |
| ERR-004 | Large request body | Send 10MB request body | HTTP 413, payload too large |
| ERR-005 | Database connection failure | Simulate DB failure | HTTP 503, service unavailable |
| ERR-006 | External service timeout | Simulate payment gateway timeout | HTTP 504, gateway timeout |
| ERR-007 | Concurrent modification | Two users modify same resource | Proper conflict handling |
| ERR-008 | Null pointer scenarios | Send null values where not expected | Graceful error handling |

### 8.5 Integration Tests

| Test ID | Test Case | Test Steps | Expected Result |
|---------|-----------|------------|-----------------|
| INT-001 | Complete purchase flow | Login → Browse → Add to cart → Checkout → Pay | All steps complete successfully |
| INT-002 | Cart persistence | Add items → Logout → Login → View cart | Cart items persisted |
| INT-003 | Order and payment linkage | Create order → Make payment → Check order status | Order status updated correctly |
| INT-004 | Stock management | Create order → Check book stock | Stock decremented correctly |
| INT-005 | Recommendation generation | Purchase books → Check recommendations | Relevant recommendations appear |
| INT-006 | Buy again flow | Complete order → Buy again → Check cart | Items added to cart correctly |
| INT-007 | Multi-item cart checkout | Add 10 items → Checkout | All items in order |
| INT-008 | Discount application | Add discounted items → Checkout | Discounts applied correctly |

---

## 9. Test Data Requirements

### 9.1 User Test Data

| User Type | Email | Password | Role | Purpose |
|-----------|-------|----------|------|---------|
| Customer 1 | customer1@test.com | Test@123 | customer | General testing |
| Customer 2 | customer2@test.com | Test@123 | customer | Multi-user scenarios |
| Admin | admin@test.com | Admin@123 | admin | Admin operations |
| Moderator | moderator@test.com | Mod@123 | moderator | Moderator operations |
| Inactive User | inactive@test.com | Test@123 | customer | Inactive account testing |
| New User | newuser@test.com | Test@123 | customer | New user scenarios |

### 9.2 Book Test Data

| Book Type | ISBN | Title | Price | Stock | Purpose |
|-----------|------|-------|-------|-------|---------|
| In Stock | 9780439708180 | Harry Potter | 24.99 | 150 | Normal operations |
| Low Stock | 9780061120084 | To Kill a Mockingbird | 18.99 | 2 | Low stock scenarios |
| Out of Stock | 9780451524935 | 1984 | 15.99 | 0 | Out of stock testing |
| Discounted | 9780316769174 | The Catcher in the Rye | 20.00 | 100 | Discount testing |
| High Price | 9780307277671 | The Road | 999.99 | 10 | High value testing |
| Inactive | 9780141439518 | Pride and Prejudice | 12.99 | 50 | Inactive book testing |

### 9.3 Category Test Data

| Category | Slug | Parent | Purpose |
|----------|------|--------|---------|
| Fiction | fiction | null | Top-level category |
| Non-Fiction | non-fiction | null | Top-level category |
| Science Fiction | science-fiction | Fiction | Subcategory testing |
| Biography | biography | Non-Fiction | Subcategory testing |
| Inactive Category | inactive-cat | null | Inactive testing |

---

## 10. Test Execution Guidelines

### 10.1 Test Environment Setup

1. **Database**: Use separate test database with seed data
2. **Authentication**: Generate test JWT tokens with various expiration times
3. **Test Data**: Load all required test data before execution
4. **Cleanup**: Reset database state between test suites
5. **Logging**: Enable detailed logging for debugging

### 10.2 Test Execution Order

1. Authentication tests (foundation for other tests)
2. Books and Categories tests (read-only operations)
3. Cart tests (state management)
4. Order tests (complex workflows)
5. Payment tests (external dependencies)
6. Recommendations tests (derived data)
7. Cross-cutting tests (security, performance)

### 10.3 Test Reporting

Each test execution should report:
- Test ID
- Test status (Pass/Fail/Skip)
- Execution time
- Request/Response details
- Error messages (if failed)
- Screenshots (for UI tests)

### 10.4 Continuous Integration

- Run smoke tests on every commit
- Run full test suite on pull requests
- Run performance tests nightly
- Run security tests weekly

---

## 11. Test Coverage Summary

| API Category | Total Scenarios | Positive | Negative | Boundary |
|--------------|----------------|----------|----------|----------|
| Authentication | 17 | 5 | 12 | 5 |
| Books | 50 | 22 | 24 | 15 |
| Categories | 7 | 4 | 2 | 3 |
| Cart | 39 | 15 | 23 | 8 |
| Orders | 33 | 18 | 13 | 11 |
| Payments | 28 | 8 | 18 | 5 |
| Recommendations | 11 | 6 | 5 | 4 |
| Cross-Cutting | 32 | - | - | - |
| **TOTAL** | **217** | **78** | **97** | **51** |

---

## 12. Appendix

### 12.1 HTTP Status Codes Reference

- **200 OK**: Successful GET, PATCH, DELETE
- **201 Created**: Successful POST creating resource
- **400 Bad Request**: Invalid input, validation error
- **401 Unauthorized**: Missing or invalid authentication
- **402 Payment Required**: Payment processing failed
- **403 Forbidden**: Insufficient permissions
- **404 Not Found**: Resource doesn't exist
- **409 Conflict**: Resource already exists
- **413 Payload Too Large**: Request body too large
- **415 Unsupported Media Type**: Invalid Content-Type
- **422 Unprocessable Entity**: Semantic validation error
- **429 Too Many Requests**: Rate limit exceeded
- **500 Internal Server Error**: Server error
- **503 Service Unavailable**: Service temporarily down
- **504 Gateway Timeout**: External service timeout

### 12.2 Common Error Codes

- `VALIDATION_ERROR`: Input validation failed
- `UNAUTHORIZED`: Authentication required or failed
- `FORBIDDEN`: Insufficient permissions
- `NOT_FOUND`: Resource not found
- `ALREADY_EXISTS`: Duplicate resource
- `PAYMENT_FAILED`: Payment processing failed
- `INSUFFICIENT_STOCK`: Not enough inventory
- `CART_EMPTY`: Cannot proceed with empty cart
- `INTERNAL_ERROR`: Server error

### 12.3 Test Tools Recommendations

- **API Testing**: Postman, REST Assured, Karate
- **Load Testing**: JMeter, Gatling, k6
- **Security Testing**: OWASP ZAP, Burp Suite
- **Automation**: Selenium, Cypress (for UI)
- **CI/CD**: Jenkins, GitHub Actions, GitLab CI

---

## Document Information

- **Version**: 1.0.0
- **Last Updated**: 2026-06-07
- **Author**: QA Team
- **Status**: Active
- **Review Cycle**: Quarterly

---

**End of Document**
