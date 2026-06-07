package com.bookstore.repository;

import com.bookstore.entity.Recommendation;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    
    List<Recommendation> findByUserIdOrderByRecommendationScoreDesc(UUID userId, Pageable pageable);
}

// Made with Bob
