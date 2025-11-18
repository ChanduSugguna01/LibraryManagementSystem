package com.library.service;

import com.library.entity.BorrowRecord;
import com.library.repository.BorrowRecordRepository;
import com.library.dto.BorrowRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Service layer for handling book borrowing and returning transactions.
 * This contains the core business logic requiring coordination of Book and User states.
 */
@Service
public class BorrowRecordService {
    private final BorrowRecordRepository recordRepository;
    private final BookService bookService;
    private final UserService userService;

    @Autowired
    public BorrowRecordService(BorrowRecordRepository recordRepository, BookService bookService, UserService userService) {
        this.recordRepository = recordRepository;
        this.bookService = bookService;
        this.userService = userService;
    }

    /**
     * Handles the complex logic of borrowing a book.
     */
    @Transactional
    public BorrowRecord borrowBook(BorrowRequest request) {
        // 1. Check if Book and User exist
        // Note: findById in services will throw RuntimeException if not found
        bookService.findById(request.getBookId());
        userService.findById(request.getUserId());

        // 2. Check if the user already has an active borrow record for this book
        if (recordRepository.findByBookIdAndUserIdAndReturnDateIsNull(request.getBookId(), request.getUserId()).isPresent()) {
            throw new RuntimeException("User " + request.getUserId() + " already has this book borrowed.");
        }

        // 3. Decrement available copies of the book (throws error if not available)
        bookService.decrementAvailableCopies(request.getBookId());

        // 4. Create and save the new borrow record
        BorrowRecord record = new BorrowRecord(request.getBookId(), request.getUserId());
        return recordRepository.save(record);
    }

    /**
     * Handles the complex logic of returning a book.
     */
    @Transactional
    public BorrowRecord returnBook(Long bookId, Long userId) {
        // 1. Find the active borrow record
        BorrowRecord record = recordRepository.findByBookIdAndUserIdAndReturnDateIsNull(bookId, userId)
                .orElseThrow(() -> new RuntimeException("No active borrow record found for Book ID: " + bookId + " and User ID: " + userId));

        // 2. Update the record with the return date
        record.setReturnDate(LocalDate.now());
        recordRepository.save(record);

        // 3. Increment available copies of the book
        bookService.incrementAvailableCopies(bookId);

        return record;
    }

    public List<BorrowRecord> getActiveBorrowsByUser(Long userId) {
        // 1. Ensure user exists before querying
        userService.findById(userId);
        return recordRepository.findByUserIdAndReturnDateIsNull(userId);
    }
}
