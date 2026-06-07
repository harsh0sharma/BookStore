package com.bookstore.service;

import com.bookstore.dto.BookDTOs;
import com.bookstore.dto.PaginationResponse;
import com.bookstore.entity.Book;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
public class BookService {

    private final BookRepository bookRepository;

    public BookDTOs.BooksResponse getAllBooks(int page, int limit, Long categoryId, Boolean featured) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<Book> bookPage;

        if (categoryId != null) {
            bookPage = bookRepository.findByCategoryIdAndIsActiveTrue(categoryId, pageable);
        } else if (Boolean.TRUE.equals(featured)) {
            bookPage = bookRepository.findByIsFeaturedTrueAndIsActiveTrue(pageable);
        } else {
            bookPage = bookRepository.findByIsActiveTrue(pageable);
        }

        List<BookDTOs.BookDTO> books = bookPage.getContent().stream()
                .map(this::mapToBookDTO)
                .collect(Collectors.toList());

        PaginationResponse pagination = buildPaginationResponse(bookPage);

        return BookDTOs.BooksResponse.builder()
                .books(books)
                .pagination(pagination)
                .build();
    }

    public BookDTOs.BookDetailDTO getBookById(UUID bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", bookId));

        return mapToBookDetailDTO(book);
    }

    public BookDTOs.SearchBooksResponse searchBooks(String query, int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<Book> bookPage = bookRepository.searchBooks(query, pageable);

        List<BookDTOs.BookDTO> books = bookPage.getContent().stream()
                .map(this::mapToBookDTO)
                .collect(Collectors.toList());

        PaginationResponse pagination = buildPaginationResponse(bookPage);

        return BookDTOs.SearchBooksResponse.builder()
                .books(books)
                .pagination(pagination)
                .query(query)
                .build();
    }

    private BookDTOs.BookDTO mapToBookDTO(Book book) {
        BigDecimal finalPrice = calculateFinalPrice(book.getPrice(), book.getDiscountPercentage());

        return BookDTOs.BookDTO.builder()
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

    private BookDTOs.BookDetailDTO mapToBookDetailDTO(Book book) {
        BigDecimal finalPrice = calculateFinalPrice(book.getPrice(), book.getDiscountPercentage());

        List<BookDTOs.ReviewDTO> reviews = book.getReviews().stream()
                .map(review -> BookDTOs.ReviewDTO.builder()
                        .id(review.getId())
                        .bookId(book.getId())
                        .userId(review.getUser().getId())
                        .userName(review.getUser().getFirstName() + " " + review.getUser().getLastName().charAt(0) + ".")
                        .rating(review.getRating())
                        .title(review.getTitle())
                        .comment(review.getComment())
                        .isVerifiedPurchase(review.getIsVerifiedPurchase())
                        .helpfulCount(review.getHelpfulCount())
                        .createdAt(review.getCreatedAt().toString())
                        .build())
                .collect(Collectors.toList());

        return BookDTOs.BookDetailDTO.builder()
                .id(book.getId())
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .subtitle(book.getSubtitle())
                .description(book.getDescription())
                .authors(book.getAuthors())
                .categoryName(book.getCategory().getName())
                .categorySlug(book.getCategory().getSlug())
                .price(book.getPrice())
                .discountPercentage(book.getDiscountPercentage())
                .finalPrice(finalPrice)
                .stockQuantity(book.getStockQuantity())
                .coverImageUrl(book.getCoverImageUrl())
                .publisher(book.getPublisher())
                .publicationDate(book.getPublicationDate())
                .language(book.getLanguage())
                .pages(book.getPages())
                .format(book.getFormat())
                .averageRating(book.getAverageRating())
                .totalReviews(book.getTotalReviews())
                .isActive(book.getIsActive())
                .isFeatured(book.getIsFeatured())
                .reviews(reviews)
                .build();
    }

    private BigDecimal calculateFinalPrice(BigDecimal price, BigDecimal discountPercentage) {
        if (discountPercentage == null || discountPercentage.compareTo(BigDecimal.ZERO) == 0) {
            return price;
        }
        BigDecimal discount = price.multiply(discountPercentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return price.subtract(discount);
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
