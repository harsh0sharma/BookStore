package com.bookstore.repository;

import com.bookstore.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {
    
    Page<Book> findByIsActiveTrue(Pageable pageable);
    
    Page<Book> findByCategoryIdAndIsActiveTrue(Long categoryId, Pageable pageable);
    
    Page<Book> findByIsFeaturedTrueAndIsActiveTrue(Pageable pageable);
    
    @Query("SELECT b FROM Book b WHERE b.isActive = true AND " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(b.description) LIKE LOWER(CONCAT('%', :query, '%')))")
    Page<Book> searchBooks(@Param("query") String query, Pageable pageable);
    
    List<Book> findTop10ByIsActiveTrueOrderByAverageRatingDesc();
}

// Made with Bob
