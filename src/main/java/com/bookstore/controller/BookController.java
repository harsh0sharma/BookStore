package com.bookstore.controller;

import com.bookstore.dto.ApiResponse;
import com.bookstore.dto.BookDTOs;
import com.bookstore.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
@Tag(name = "Books", description = "Book catalog operations")
public class BookController {

    private final BookService bookService;

    @GetMapping
    @Operation(summary = "Get all books", description = "Retrieve paginated list of books with optional filters")
    public ResponseEntity<ApiResponse<BookDTOs.BooksResponse>> getAllBooks(
            @Parameter(description = "Page number (1-based)") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "Items per page") @RequestParam(defaultValue = "20") int limit,
            @Parameter(description = "Filter by category ID") @RequestParam(required = false) Long categoryId,
            @Parameter(description = "Filter featured books") @RequestParam(required = false) Boolean featured) {
        
        BookDTOs.BooksResponse response = bookService.getAllBooks(page, limit, categoryId, featured);
        return ResponseEntity.ok(ApiResponse.<BookDTOs.BooksResponse>builder()
                .success(true)
                .data(response)
                .build());
    }

    @GetMapping("/{bookId}")
    @Operation(summary = "Get book by ID", description = "Retrieve detailed information about a specific book")
    public ResponseEntity<ApiResponse<BookDTOs.BookDetailDTO>> getBookById(
            @Parameter(description = "Book UUID") @PathVariable UUID bookId) {
        
        BookDTOs.BookDetailDTO response = bookService.getBookById(bookId);
        return ResponseEntity.ok(ApiResponse.<BookDTOs.BookDetailDTO>builder()
                .success(true)
                .data(response)
                .build());
    }

    @GetMapping("/search")
    @Operation(summary = "Search books", description = "Full-text search across book titles and descriptions")
    public ResponseEntity<ApiResponse<BookDTOs.SearchBooksResponse>> searchBooks(
            @Parameter(description = "Search query", required = true) @RequestParam String q,
            @Parameter(description = "Page number (1-based)") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "Items per page") @RequestParam(defaultValue = "20") int limit) {
        
        BookDTOs.SearchBooksResponse response = bookService.searchBooks(q, page, limit);
        return ResponseEntity.ok(ApiResponse.<BookDTOs.SearchBooksResponse>builder()
                .success(true)
                .data(response)
                .build());
    }
}

// Made with Bob
