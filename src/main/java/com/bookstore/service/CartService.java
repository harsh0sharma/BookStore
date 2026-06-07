package com.bookstore.service;

import com.bookstore.dto.CartDTOs;
import com.bookstore.entity.*;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    
    private static final BigDecimal TAX_RATE = new BigDecimal("0.10"); // 10% tax

    public CartDTOs.CartDTO getCart(UUID userId) {
        Cart cart = getOrCreateCart(userId);
        return mapToCartDTO(cart);
    }

    @Transactional
    public CartDTOs.CartDTO addItemToCart(UUID userId, CartDTOs.AddCartItemRequest request) {
        Cart cart = getOrCreateCart(userId);
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", request.getBookId()));

        if (!book.getIsActive()) {
            throw new BadRequestException("Book is not available");
        }

        if (book.getStockQuantity() < request.getQuantity()) {
            throw new BadRequestException("Insufficient stock. Available: " + book.getStockQuantity());
        }

        // Check if item already exists in cart
        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getBook().getId().equals(request.getBookId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            int newQuantity = existingItem.getQuantity() + request.getQuantity();
            if (book.getStockQuantity() < newQuantity) {
                throw new BadRequestException("Insufficient stock. Available: " + book.getStockQuantity());
            }
            existingItem.setQuantity(newQuantity);
            cartItemRepository.save(existingItem);
        } else {
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .book(book)
                    .quantity(request.getQuantity())
                    .unitPrice(calculateFinalPrice(book.getPrice(), book.getDiscountPercentage()))
                    .build();
            cart.getItems().add(newItem);
            cartItemRepository.save(newItem);
        }

        cart = cartRepository.save(cart);
        return mapToCartDTO(cart);
    }

    @Transactional
    public CartDTOs.CartDTO updateCartItem(UUID userId, Long itemId, CartDTOs.UpdateCartItemRequest request) {
        Cart cart = getOrCreateCart(userId);
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item", "id", itemId));

        if (!item.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException("Cart item does not belong to user");
        }

        if (item.getBook().getStockQuantity() < request.getQuantity()) {
            throw new BadRequestException("Insufficient stock. Available: " + item.getBook().getStockQuantity());
        }

        item.setQuantity(request.getQuantity());
        cartItemRepository.save(item);

        cart = cartRepository.findById(cart.getId()).orElseThrow();
        return mapToCartDTO(cart);
    }

    @Transactional
    public CartDTOs.CartDTO removeCartItem(UUID userId, Long itemId) {
        Cart cart = getOrCreateCart(userId);
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item", "id", itemId));

        if (!item.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException("Cart item does not belong to user");
        }

        cart.getItems().remove(item);
        cartItemRepository.delete(item);

        cart = cartRepository.findById(cart.getId()).orElseThrow();
        return mapToCartDTO(cart);
    }

    @Transactional
    public void clearCart(UUID userId) {
        Cart cart = getOrCreateCart(userId);
        cartItemRepository.deleteAll(cart.getItems());
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    private Cart getOrCreateCart(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        
        return cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .user(user)
                            .build();
                    return cartRepository.save(newCart);
                });
    }

    private CartDTOs.CartDTO mapToCartDTO(Cart cart) {
        List<CartDTOs.CartItemDTO> items = cart.getItems().stream()
                .map(this::mapToCartItemDTO)
                .collect(Collectors.toList());

        BigDecimal subtotal = items.stream()
                .map(CartDTOs.CartItemDTO::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal estimatedTax = subtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal estimatedTotal = subtotal.add(estimatedTax);

        int totalItems = items.size();
        int totalQuantity = items.stream()
                .mapToInt(CartDTOs.CartItemDTO::getQuantity)
                .sum();

        return CartDTOs.CartDTO.builder()
                .id(cart.getId())
                .userId(cart.getUser().getId())
                .items(items)
                .totalItems(totalItems)
                .totalQuantity(totalQuantity)
                .subtotal(subtotal)
                .estimatedTax(estimatedTax)
                .estimatedTotal(estimatedTotal)
                .updatedAt(cart.getUpdatedAt())
                .build();
    }

    private CartDTOs.CartItemDTO mapToCartItemDTO(CartItem item) {
        Book book = item.getBook();
        BigDecimal unitPrice = calculateFinalPrice(book.getPrice(), book.getDiscountPercentage());
        BigDecimal totalPrice = unitPrice.multiply(BigDecimal.valueOf(item.getQuantity()));

        return CartDTOs.CartItemDTO.builder()
                .id(item.getId())
                .cartId(item.getCart().getId())
                .book(mapToBookDTO(book))
                .quantity(item.getQuantity())
                .unitPrice(unitPrice)
                .totalPrice(totalPrice)
                .addedAt(item.getAddedAt())
                .build();
    }

    private com.bookstore.dto.BookDTOs.BookDTO mapToBookDTO(Book book) {
        BigDecimal finalPrice = calculateFinalPrice(book.getPrice(), book.getDiscountPercentage());

        return com.bookstore.dto.BookDTOs.BookDTO.builder()
                .id(book.getId())
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .subtitle(book.getSubtitle())
                .authors(book.getAuthors())
                .categoryName(book.getCategory().getName())
                .categorySlug(book.getCategory().getSlug())
                .price(book.getPrice())
                .discountPercentage(book.getDiscountPercentage())
                .finalPrice(finalPrice)
                .stockQuantity(book.getStockQuantity())
                .coverImageUrl(book.getCoverImageUrl())
                .averageRating(book.getAverageRating())
                .totalReviews(book.getTotalReviews())
                .isActive(book.getIsActive())
                .isFeatured(book.getIsFeatured())
                .build();
    }

    private BigDecimal calculateFinalPrice(BigDecimal price, BigDecimal discountPercentage) {
        if (discountPercentage == null || discountPercentage.compareTo(BigDecimal.ZERO) == 0) {
            return price;
        }
        BigDecimal discount = price.multiply(discountPercentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return price.subtract(discount);
    }
}

// Made with Bob