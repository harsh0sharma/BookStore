package com.bookstore.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentDTOs {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MakePaymentRequest {
        @NotNull(message = "Order ID is required")
        private UUID orderId;

        @NotNull(message = "Payment method is required")
        private String paymentMethod;

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be positive")
        private BigDecimal amount;

        private PaymentDetails paymentDetails;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentDetails {
        private String cardNumber;
        private String cardHolderName;
        private Integer expiryMonth;
        private Integer expiryYear;
        private String cvv;
    }
}

// Made with Bob
