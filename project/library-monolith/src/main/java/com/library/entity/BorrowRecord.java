package com.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Tracks a borrowing transaction between a user and a book.
 */
@Entity
@Data
@NoArgsConstructor
public class BorrowRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate borrowDate;
    private LocalDate returnDate; // Null if not yet returned

    private Long bookId; // Storing IDs instead of full objects to simplify the monolith and prepare for microservices split
    private Long userId;

    public BorrowRecord(Long bookId, Long userId) {
        this.bookId = bookId;
        this.userId = userId;
        this.borrowDate = LocalDate.now();
    }
}
