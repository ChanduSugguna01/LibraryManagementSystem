package com.library.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for handling a book borrowing request.
 */
@Data
@NoArgsConstructor
public class BorrowRequest {
    private Long bookId;
    private Long userId;
}
