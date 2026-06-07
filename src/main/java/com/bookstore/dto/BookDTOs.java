package com.bookstore.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class BookDTOs {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookDTO {
        private UUID id;
        private String isbn;
        private String title;
        private String subtitle;
        private List<String> authors;
        private String categoryName;
        private String categorySlug;
        private BigDecimal price;
        private BigDecimal discountPercentage;
        private BigDecimal finalPrice;
        private Integer stockQuantity;
        private String coverImageUrl;
        private BigDecimal averageRating;
        private Integer totalReviews;
        private Boolean isActive;
        private Boolean isFeatured;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookDetailDTO {
        private UUID id;
        private String isbn;
        private String title;
        private String subtitle;
        private String description;
        private List<String> authors;
        private String categoryName;
        private String categorySlug;
        private BigDecimal price;
        private BigDecimal discountPercentage;
        private BigDecimal finalPrice;
        private Integer stockQuantity;
        private String coverImageUrl;
        private String publisher;
        private LocalDate publicationDate;
        private String language;
        private Integer pages;
        private String format;
        private BigDecimal averageRating;
        private Integer totalReviews;
        private Boolean isActive;
        private Boolean isFeatured;
        private List<ReviewDTO> reviews;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReviewDTO {
        private Long id;
        private UUID bookId;
        private UUID userId;
        private String userName;
        private Integer rating;
        private String title;
        private String comment;
        private Boolean isVerifiedPurchase;
        private Integer helpfulCount;
        private String createdAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BooksResponse {
        private List<BookDTO> books;
        private PaginationResponse pagination;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SearchBooksResponse {
        private List<BookDTO> books;
        private PaginationResponse pagination;
        private String query;
    }
}

// Made with Bob
