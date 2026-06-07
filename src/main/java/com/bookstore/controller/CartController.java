package com.bookstore.controller;

import com.bookstore.dto.ApiResponse;
import com.bookstore.dto.CartDTOs;
import com.bookstore.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
@Tag(name = "Cart", description = "Shopping cart operations")
@SecurityRequirement(name = "bearerAuth")
public class CartController {

    private final CartService cartService;

    @GetMapping
    @Operation(summary = "Get cart", description = "Retrieve current user's shopping cart")
    public ResponseEntity<ApiResponse<CartDTOs.CartDTO>> getCart(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        CartDTOs.CartDTO cart = cartService.getCart(userId);
        return ResponseEntity.ok(ApiResponse.<CartDTOs.CartDTO>builder()
                .success(true)
                .data(cart)
                .build());
    }

    @PostMapping("/items")
    @Operation(summary = "Add item to cart", description = "Add a book to the shopping cart")
    public ResponseEntity<ApiResponse<CartDTOs.CartDTO>> addItemToCart(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CartDTOs.AddCartItemRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        CartDTOs.CartDTO cart = cartService.addItemToCart(userId, request);
        return ResponseEntity.ok(ApiResponse.<CartDTOs.CartDTO>builder()
                .success(true)
                .data(cart)
                .message("Item added to cart")
                .build());
    }

    @PutMapping("/items/{itemId}")
    @Operation(summary = "Update cart item", description = "Update quantity of a cart item")
    public ResponseEntity<ApiResponse<CartDTOs.CartDTO>> updateCartItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Cart item ID") @PathVariable Long itemId,
            @Valid @RequestBody CartDTOs.UpdateCartItemRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        CartDTOs.CartDTO cart = cartService.updateCartItem(userId, itemId, request);
        return ResponseEntity.ok(ApiResponse.<CartDTOs.CartDTO>builder()
                .success(true)
                .data(cart)
                .message("Cart item updated")
                .build());
    }

    @DeleteMapping("/items/{itemId}")
    @Operation(summary = "Remove cart item", description = "Remove an item from the cart")
    public ResponseEntity<ApiResponse<CartDTOs.CartDTO>> removeCartItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Cart item ID") @PathVariable Long itemId) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        CartDTOs.CartDTO cart = cartService.removeCartItem(userId, itemId);
        return ResponseEntity.ok(ApiResponse.<CartDTOs.CartDTO>builder()
                .success(true)
                .data(cart)
                .message("Item removed from cart")
                .build());
    }

    @DeleteMapping
    @Operation(summary = "Clear cart", description = "Remove all items from the cart")
    public ResponseEntity<ApiResponse<Void>> clearCart(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        cartService.clearCart(userId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Cart cleared")
                .build());
    }
}

// Made with Bob