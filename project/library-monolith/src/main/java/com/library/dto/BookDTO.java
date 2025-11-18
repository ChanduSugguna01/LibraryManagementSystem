package com.library.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Book creation and retrieval.
 */
@Data
@NoArgsConstructor
public class BookDTO {
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private int totalCopies;
    private int availableCopies;
}
