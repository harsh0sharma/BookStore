package com.bookstore.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationDTO {
    
    private Long id;
    private BookDTOs.BookDTO book;
    private BigDecimal recommendationScore;
    private String recommendationReason;
    private BasedOnBook basedOnBook;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BasedOnBook {
        private UUID id;
        private String title;
    }
}

// Made with Bob
