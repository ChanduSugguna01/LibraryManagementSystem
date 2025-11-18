package com.library.borrow.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class BorrowRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate borrowDate;
    private LocalDate returnDate;

    private Long bookId;
    private Long userId;

    public BorrowRecord(Long bookId, Long userId) {
        this.bookId = bookId;
        this.userId = userId;
        this.borrowDate = LocalDate.now();
    }
}

