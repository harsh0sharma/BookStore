package com.bookstore.service;

import com.bookstore.dto.PaginationResponse;
import com.bookstore.dto.ReviewDTOs;
import com.bookstore.entity.Book;
import com.bookstore.entity.Review;
import com.bookstore.entity.User;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.ReviewRepository;
import com.bookstore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public ReviewDTOs.ReviewsResponse getBookReviews(UUID bookId, int page, int limit) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", bookId));

        Pageable pageable = PageRequest.of(page - 1, limit, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Review> reviewPage = reviewRepository.findByBookId(bookId, pageable);

        List<ReviewDTOs.ReviewDTO> reviews = reviewPage.getContent().stream()
                .map(this::mapToReviewDTO)
                .collect(Collectors.toList());

        PaginationResponse pagination = buildPaginationResponse(reviewPage);

        return ReviewDTOs.ReviewsResponse.builder()
                .reviews(reviews)
                .pagination(pagination)
                .build();
    }

    public ReviewDTOs.ReviewsResponse getUserReviews(UUID userId, int page, int limit) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Pageable pageable = PageRequest.of(page - 1, limit, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Review> reviewPage = reviewRepository.findByUserId(userId, pageable);

        List<ReviewDTOs.ReviewDTO> reviews = reviewPage.getContent().stream()
                .map(this::mapToReviewDTO)
                .collect(Collectors.toList());

        PaginationResponse pagination = buildPaginationResponse(reviewPage);

        return ReviewDTOs.ReviewsResponse.builder()
                .reviews(reviews)
                .pagination(pagination)
                .build();
    }

    @Transactional
    public ReviewDTOs.ReviewDTO createReview(UUID userId, ReviewDTOs.CreateReviewRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", request.getBookId()));

        // Check if user already reviewed this book
        if (reviewRepository.existsByUserIdAndBookId(userId, request.getBookId())) {
            throw new BadRequestException("You have already reviewed this book");
        }

        Review review = Review.builder()
                .book(book)
                .user(user)
                .rating(request.getRating())
                .title(request.getTitle())
                .comment(request.getComment())
                .isVerifiedPurchase(false) // Would need to check order history
                .helpfulCount(0)
                .build();

        review = reviewRepository.save(review);

        // Update book rating
        updateBookRating(book);

        return mapToReviewDTO(review);
    }

    @Transactional
    public ReviewDTOs.ReviewDTO updateReview(UUID userId, Long reviewId, ReviewDTOs.UpdateReviewRequest request) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));

        if (!review.getUser().getId().equals(userId)) {
            throw new BadRequestException("You can only update your own reviews");
        }

        review.setRating(request.getRating());
        review.setTitle(request.getTitle());
        review.setComment(request.getComment());

        review = reviewRepository.save(review);

        // Update book rating
        updateBookRating(review.getBook());

        return mapToReviewDTO(review);
    }

    @Transactional
    public void deleteReview(UUID userId, Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));

        if (!review.getUser().getId().equals(userId)) {
            throw new BadRequestException("You can only delete your own reviews");
        }

        Book book = review.getBook();
        reviewRepository.delete(review);

        // Update book rating
        updateBookRating(book);
    }

    private void updateBookRating(Book book) {
        List<Review> reviews = reviewRepository.findByBookIdOrderByCreatedAtDesc(book.getId());
        
        if (reviews.isEmpty()) {
            book.setAverageRating(BigDecimal.ZERO);
            book.setTotalReviews(0);
        } else {
            double avgRating = reviews.stream()
                    .mapToInt(Review::getRating)
                    .average()
                    .orElse(0.0);
            
            book.setAverageRating(BigDecimal.valueOf(avgRating).setScale(2, RoundingMode.HALF_UP));
            book.setTotalReviews(reviews.size());
        }
        
        bookRepository.save(book);
    }

    private ReviewDTOs.ReviewDTO mapToReviewDTO(Review review) {
        return ReviewDTOs.ReviewDTO.builder()
                .id(review.getId())
                .bookId(review.getBook().getId())
                .userId(review.getUser().getId())
                .userName(review.getUser().getFirstName() + " " + review.getUser().getLastName().charAt(0) + ".")
                .rating(review.getRating())
                .title(review.getTitle())
                .comment(review.getComment())
                .isVerifiedPurchase(review.getIsVerifiedPurchase())
                .helpfulCount(review.getHelpfulCount())
                .createdAt(review.getCreatedAt())
                .build();
    }

    private PaginationResponse buildPaginationResponse(Page<?> page) {
        return PaginationResponse.builder()
                .currentPage(page.getNumber() + 1)
                .totalPages(page.getTotalPages())
                .totalItems(page.getTotalElements())
                .itemsPerPage(page.getSize())
                .hasNextPage(page.hasNext())
                .hasPreviousPage(page.hasPrevious())
                .build();
    }
}

// Made with Bob