package com.bookstore.repository;

import com.bookstore.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    
    Page<Review> findByBookId(UUID bookId, Pageable pageable);
    
    List<Review> findByBookIdOrderByCreatedAtDesc(UUID bookId);
    
    Page<Review> findByUserId(UUID userId, Pageable pageable);
    
    boolean existsByUserIdAndBookId(UUID userId, UUID bookId);
}

// Made with Bob