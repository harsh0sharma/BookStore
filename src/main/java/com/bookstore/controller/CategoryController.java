package com.bookstore.controller;

import com.bookstore.dto.ApiResponse;
import com.bookstore.dto.CategoryDTO;
import com.bookstore.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@Tag(name = "Categories", description = "Book category operations")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    @Operation(summary = "Get all categories", description = "Retrieve all active categories with subcategories")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getAllCategories() {
        List<CategoryDTO> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.<List<CategoryDTO>>builder()
                .success(true)
                .data(categories)
                .build());
    }

    @GetMapping("/{slug}")
    @Operation(summary = "Get category by slug", description = "Retrieve category details by slug")
    public ResponseEntity<ApiResponse<CategoryDTO>> getCategoryBySlug(
            @Parameter(description = "Category slug") @PathVariable String slug) {
        CategoryDTO category = categoryService.getCategoryBySlug(slug);
        return ResponseEntity.ok(ApiResponse.<CategoryDTO>builder()
                .success(true)
                .data(category)
                .build());
    }

    @GetMapping("/id/{id}")
    @Operation(summary = "Get category by ID", description = "Retrieve category details by ID")
    public ResponseEntity<ApiResponse<CategoryDTO>> getCategoryById(
            @Parameter(description = "Category ID") @PathVariable Long id) {
        CategoryDTO category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(ApiResponse.<CategoryDTO>builder()
                .success(true)
                .data(category)
                .build());
    }
}

// Made with Bob