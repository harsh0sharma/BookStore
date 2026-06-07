package com.bookstore.repository;

import com.bookstore.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    List<Category> findByIsActiveTrueOrderByDisplayOrderAsc();
    
    List<Category> findByParentIdIsNullAndIsActiveTrueOrderByDisplayOrder();
    
    Optional<Category> findBySlug(String slug);
    
    Optional<Category> findBySlugAndIsActiveTrue(String slug);
}

// Made with Bob
