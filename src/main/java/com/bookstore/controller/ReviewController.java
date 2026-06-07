package com.bookstore.controller;

import com.bookstore.dto.ApiResponse;
import com.bookstore.dto.ReviewDTOs;
import com.bookstore.service.ReviewService;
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
@RequestMapping("/reviews")
@RequiredArgsConstructor
@Tag(name = "Reviews", description = "Book review operations")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/book/{bookId}")
    @Operation(summary = "Get book reviews", description = "Retrieve paginated reviews for a specific book")
    public ResponseEntity<ApiResponse<ReviewDTOs.ReviewsResponse>> getBookReviews(
            @Parameter(description = "Book UUID") @PathVariable UUID bookId,
            @Parameter(description = "Page number (1-based)") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "Items per page") @RequestParam(defaultValue = "10") int limit) {
        ReviewDTOs.ReviewsResponse response = reviewService.getBookReviews(bookId, page, limit);
        return ResponseEntity.ok(ApiResponse.<ReviewDTOs.ReviewsResponse>builder()
                .success(true)
                .data(response)
                .build());
    }

    @GetMapping("/user")
    @Operation(summary = "Get user reviews", description = "Retrieve paginated reviews by current user")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<ReviewDTOs.ReviewsResponse>> getUserReviews(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Page number (1-based)") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "Items per page") @RequestParam(defaultValue = "10") int limit) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        ReviewDTOs.ReviewsResponse response = reviewService.getUserReviews(userId, page, limit);
        return ResponseEntity.ok(ApiResponse.<ReviewDTOs.ReviewsResponse>builder()
                .success(true)
                .data(response)
                .build());
    }

    @PostMapping
    @Operation(summary = "Create review", description = "Create a new review for a book")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<ReviewDTOs.ReviewDTO>> createReview(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ReviewDTOs.CreateReviewRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        ReviewDTOs.ReviewDTO review = reviewService.createReview(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<ReviewDTOs.ReviewDTO>builder()
                        .success(true)
                        .data(review)
                        .message("Review created successfully")
                        .build());
    }

    @PutMapping("/{reviewId}")
    @Operation(summary = "Update review", description = "Update an existing review")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<ReviewDTOs.ReviewDTO>> updateReview(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Review ID") @PathVariable Long reviewId,
            @Valid @RequestBody ReviewDTOs.UpdateReviewRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        ReviewDTOs.ReviewDTO review = reviewService.updateReview(userId, reviewId, request);
        return ResponseEntity.ok(ApiResponse.<ReviewDTOs.ReviewDTO>builder()
                .success(true)
                .data(review)
                .message("Review updated successfully")
                .build());
    }

    @DeleteMapping("/{reviewId}")
    @Operation(summary = "Delete review", description = "Delete a review")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Review ID") @PathVariable Long reviewId) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        reviewService.deleteReview(userId, reviewId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Review deleted successfully")
                .build());
    }
}

// Made with Bob