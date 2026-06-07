# Spring Boot 3 Application - Implementation Guide

## Generated Components

### ✅ Completed

#### 1. Project Structure
```
src/main/java/com/bookstore/
├── BookstoreApplication.java          # Main application class
├── config/                             # Configuration classes
├── controller/                         # REST controllers
├── dto/                                # Data Transfer Objects
│   ├── ApiResponse.java
│   ├── ErrorResponse.java
│   ├── PaginationResponse.java
│   ├── AuthDTOs.java
│   ├── BookDTOs.java
│   ├── CartDTOs.java
│   ├── OrderDTOs.java
│   ├── PaymentDTOs.java
│   ├── CategoryDTO.java
│   └── RecommendationDTO.java
├── entity/                             # JPA entities
│   ├── User.java
│   ├── Book.java
│   ├── Category.java
│   ├── Review.java
│   ├── Cart.java
│   ├── CartItem.java
│   ├── Order.java
│   ├── OrderItem.java
│   ├── Address.java
│   ├── Payment.java
│   └── Recommendation.java
├── exception/                          # Exception handling
│   ├── ResourceNotFoundException.java
│   ├── BadRequestException.java
│   └── GlobalExceptionHandler.java
├── repository/                         # JPA repositories
│   ├── UserRepository.java
│   ├── BookRepository.java
│   ├── CategoryRepository.java
│   ├── CartRepository.java
│   ├── CartItemRepository.java
│   ├── OrderRepository.java
│   ├── PaymentRepository.java
│   └── RecommendationRepository.java
├── security/                           # Security configuration
└── service/                            # Business logic
    ├── AuthService.java
    └── BookService.java
```

#### 2. Dependencies (pom.xml)
- Spring Boot 3.2.0
- Java 21
- Spring Web
- Spring Data JPA
- Spring Security
- PostgreSQL Driver
- Lombok
- JWT (jjwt 0.12.3)
- SpringDoc OpenAPI 2.3.0
- Validation

#### 3. Configuration (application.properties)
- Database connection (PostgreSQL)
- JPA/Hibernate settings
- JWT configuration
- API documentation
- Logging

### 🔨 To Be Implemented

#### 1. Security Configuration

Create `src/main/java/com/bookstore/security/` with:

**JwtTokenProvider.java**
```java
@Component
public class JwtTokenProvider {
    @Value("${jwt.secret}")
    private String jwtSecret;
    
    @Value("${jwt.expiration}")
    private long jwtExpiration;
    
    public String generateToken(Authentication authentication) {
        // Generate JWT token
    }
    
    public boolean validateToken(String token) {
        // Validate JWT token
    }
    
    public String getUserEmailFromToken(String token) {
        // Extract email from token
    }
    
    public long getExpirationTime() {
        return jwtExpiration / 1000;
    }
}
```

**JwtAuthenticationFilter.java**
```java
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    // Filter to validate JWT tokens
}
```

**SecurityConfig.java**
```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        // Configure security
        return http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**", "/books/**", "/categories/**").permitAll()
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .build();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
```

**CustomUserDetailsService.java**
```java
@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    
    @Override
    public UserDetails loadUserByUsername(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPasswordHash())
            .authorities(user.getRole().name())
            .build();
    }
}
```

#### 2. Remaining Services

**CategoryService.java**
```java
@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    
    public List<CategoryDTO> getAllCategories(boolean includeInactive) {
        // Implement category retrieval with hierarchical structure
    }
}
```

**CartService.java**
```java
@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;
    
    public CartDTOs.CartDTO getCart(UUID userId) {
        // Get or create cart for user
    }
    
    public CartDTOs.CartItemDTO addItem(UUID userId, AddCartItemRequest request) {
        // Add item to cart
    }
    
    public void removeItem(UUID userId, Long itemId) {
        // Remove item from cart
    }
    
    public CartDTOs.CartItemDTO updateItem(UUID userId, Long itemId, UpdateCartItemRequest request) {
        // Update item quantity
    }
}
```

**OrderService.java**
```java
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartService cartService;
    
    public OrderDTOs.OrderDetailDTO createOrder(UUID userId, CreateOrderRequest request) {
        // Create order from cart
    }
    
    public OrderDTOs.OrdersResponse getOrders(UUID userId, int page, int limit) {
        // Get user orders with pagination
    }
    
    public OrderDTOs.OrderDetailDTO getOrderById(UUID userId, UUID orderId) {
        // Get order details
    }
    
    public OrderDTOs.BuyAgainResponse buyAgain(UUID userId, UUID orderId) {
        // Add order items to cart
    }
}
```

**PaymentService.java**
```java
@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    
    public OrderDTOs.PaymentDTO makePayment(UUID userId, MakePaymentRequest request) {
        // Process payment
    }
    
    public OrderDTOs.PaymentDTO getPaymentById(UUID userId, UUID paymentId) {
        // Get payment details
    }
}
```

**RecommendationService.java**
```java
@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    
    public List<RecommendationDTO> getRecommendations(UUID userId, int limit) {
        // Get personalized recommendations
    }
}
```

#### 3. Controllers

**AuthController.java**
```java
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.<LoginResponse>builder()
            .success(true)
            .data(response)
            .build());
    }
}
```

**BookController.java**
```java
@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<BooksResponse>> getAllBooks(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Boolean featured) {
        // Implementation
    }
    
    @GetMapping("/{bookId}")
    public ResponseEntity<ApiResponse<BookDetailDTO>> getBookById(@PathVariable UUID bookId) {
        // Implementation
    }
    
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<SearchBooksResponse>> searchBooks(
            @RequestParam String q,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit) {
        // Implementation
    }
}
```

**CategoryController.java**
```java
@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getAllCategories(
            @RequestParam(defaultValue = "false") boolean includeInactive) {
        // Implementation
    }
}
```

**CartController.java**
```java
@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    
    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<CartDTO>> getCart(Authentication authentication) {
        // Implementation
    }
    
    @PostMapping("/items")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<CartItemDTO>> addItem(
            @Valid @RequestBody AddCartItemRequest request,
            Authentication authentication) {
        // Implementation
    }
    
    @DeleteMapping("/items/{itemId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> removeItem(
            @PathVariable Long itemId,
            Authentication authentication) {
        // Implementation
    }
    
    @PatchMapping("/items/{itemId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<CartItemDTO>> updateItem(
            @PathVariable Long itemId,
            @Valid @RequestBody UpdateCartItemRequest request,
            Authentication authentication) {
        // Implementation
    }
}
```

**OrderController.java**, **PaymentController.java**, **RecommendationController.java** - Follow similar patterns.

## Running the Application

### Prerequisites
1. Java 21 installed
2. Maven installed
3. PostgreSQL database running
4. Database schema created (use schema.sql from database folder)

### Steps

1. **Update application.properties** with your database credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bookstore_db
spring.datasource.username=your_username
spring.datasource.password=your_password
jwt.secret=your-256-bit-secret-key-here
```

2. **Build the project**:
```bash
cd ecommerce-bookstore-backend
mvn clean install
```

3. **Run the application**:
```bash
mvn spring-boot:run
```

4. **Access the API**:
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

## Testing

### Sample API Calls

**Login**:
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password123"}'
```

**Get Books**:
```bash
curl http://localhost:8080/books?page=1&limit=20
```

**Get Book Details**:
```bash
curl http://localhost:8080/books/{bookId}
```

**Add to Cart** (requires authentication):
```bash
curl -X POST http://localhost:8080/cart/items \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{"bookId":"uuid","quantity":2}'
```

## Key Features Implemented

✅ Entity-Relationship mapping with JPA
✅ Repository layer with custom queries
✅ Service layer with business logic
✅ DTO pattern for API responses
✅ Global exception handling
✅ Validation annotations
✅ Pagination support
✅ JWT authentication structure
✅ OpenAPI/Swagger documentation
✅ Transaction management
✅ Lombok for boilerplate reduction

## Next Steps

1. Complete security configuration
2. Implement remaining service methods
3. Create all controller endpoints
4. Add unit tests
5. Add integration tests
6. Configure CORS if needed
7. Add API rate limiting
8. Implement caching (Redis)
9. Add monitoring (Actuator)
10. Deploy to production

## Notes

- All entities use appropriate JPA annotations
- Repositories extend JpaRepository for CRUD operations
- Services are transactional where needed
- DTOs separate internal models from API contracts
- Exception handling provides consistent error responses
- Security is stateless using JWT tokens
- API follows RESTful conventions
- Code follows Spring Boot best practices