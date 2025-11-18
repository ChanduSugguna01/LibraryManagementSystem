package com.library.repository;

import com.library.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for managing BorrowRecord entities.
 */
@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    /**
     * Finds active (not returned) borrowing records for a specific book and user.
     */
    Optional<BorrowRecord> findByBookIdAndUserIdAndReturnDateIsNull(Long bookId, Long userId);

    /**
     * Finds all active (not returned) borrowing records for a specific user.
     */
    List<BorrowRecord> findByUserIdAndReturnDateIsNull(Long userId);
}
