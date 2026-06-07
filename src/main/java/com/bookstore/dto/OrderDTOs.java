package com.bookstore.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class OrderDTOs {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderDTO {
        private UUID id;
        private String orderNumber;
        private UUID userId;
        private String status;
        private BigDecimal subtotal;
        private BigDecimal discountAmount;
        private BigDecimal taxAmount;
        private BigDecimal shippingCost;
        private BigDecimal totalAmount;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private LocalDateTime shippedAt;
        private LocalDateTime deliveredAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderDetailDTO {
        private UUID id;
        private String orderNumber;
        private UUID userId;
        private String status;
        private BigDecimal subtotal;
        private BigDecimal discountAmount;
        private BigDecimal taxAmount;
        private BigDecimal shippingCost;
        private BigDecimal totalAmount;
        private List<OrderItemDTO> items;
        private AddressDTO shippingAddress;
        private AddressDTO billingAddress;
        private PaymentDTO payment;
        private String notes;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private LocalDateTime shippedAt;
        private LocalDateTime deliveredAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemDTO {
        private Long id;
        private UUID orderId;
        private BookDTOs.BookDTO book;
        private Integer quantity;
        private BigDecimal unitPrice;
        private BigDecimal discountAmount;
        private BigDecimal totalPrice;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddressDTO {
        private Long id;
        private UUID userId;
        private String addressType;
        private String fullName;
        private String phone;
        private String addressLine1;
        private String addressLine2;
        private String city;
        private String state;
        private String postalCode;
        private String country;
        private Boolean isDefault;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentDTO {
        private UUID id;
        private UUID orderId;
        private String paymentMethod;
        private String paymentStatus;
        private BigDecimal amount;
        private String transactionId;
        private LocalDateTime paidAt;
        private LocalDateTime createdAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateOrderRequest {
        @NotNull(message = "Shipping address ID is required")
        private Long shippingAddressId;

        @NotNull(message = "Billing address ID is required")
        private Long billingAddressId;

        private String notes;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrdersResponse {
        private List<OrderDTO> orders;
        private PaginationResponse pagination;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BuyAgainResponse {
        private Integer itemsAdded;
        private CartDTOs.CartDTO cart;
    }
}

// Made with Bob
