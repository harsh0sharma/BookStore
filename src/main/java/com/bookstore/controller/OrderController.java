package com.bookstore.controller;

import com.bookstore.dto.ApiResponse;
import com.bookstore.dto.OrderDTOs;
import com.bookstore.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order management operations")
@SecurityRequirement(name = "bearerAuth")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    @Operation(summary = "Get orders", description = "Retrieve paginated list of user's orders")
    public ResponseEntity<ApiResponse<OrderDTOs.OrdersResponse>> getOrders(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Page number (1-based)") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "Items per page") @RequestParam(defaultValue = "10") int limit) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        OrderDTOs.OrdersResponse response = orderService.getOrders(userId, page, limit);
        return ResponseEntity.ok(ApiResponse.<OrderDTOs.OrdersResponse>builder()
                .success(true)
                .data(response)
                .build());
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "Get order by ID", description = "Retrieve detailed information about a specific order")
    public ResponseEntity<ApiResponse<OrderDTOs.OrderDetailDTO>> getOrderById(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Order UUID") @PathVariable UUID orderId) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        OrderDTOs.OrderDetailDTO order = orderService.getOrderById(userId, orderId);
        return ResponseEntity.ok(ApiResponse.<OrderDTOs.OrderDetailDTO>builder()
                .success(true)
                .data(order)
                .build());
    }

    @PostMapping
    @Operation(summary = "Create order", description = "Create a new order from cart items")
    public ResponseEntity<ApiResponse<OrderDTOs.OrderDetailDTO>> createOrder(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody OrderDTOs.CreateOrderRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        OrderDTOs.OrderDetailDTO order = orderService.createOrder(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<OrderDTOs.OrderDetailDTO>builder()
                        .success(true)
                        .data(order)
                        .message("Order created successfully")
                        .build());
    }

    @PostMapping("/{orderId}/cancel")
    @Operation(summary = "Cancel order", description = "Cancel a pending order")
    public ResponseEntity<ApiResponse<OrderDTOs.OrderDetailDTO>> cancelOrder(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Order UUID") @PathVariable UUID orderId) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        OrderDTOs.OrderDetailDTO order = orderService.cancelOrder(userId, orderId);
        return ResponseEntity.ok(ApiResponse.<OrderDTOs.OrderDetailDTO>builder()
                .success(true)
                .data(order)
                .message("Order cancelled successfully")
                .build());
    }
}

// Made with Bob