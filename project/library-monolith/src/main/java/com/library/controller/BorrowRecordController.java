package com.library.controller;

import com.library.entity.BorrowRecord;
import com.library.dto.BorrowRequest;
import com.library.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST Controller for managing Borrow/Return operations.
 * Mapped to /api/borrows.
 */
@RestController
@RequestMapping("/api/borrows")
public class BorrowRecordController {
    private final BorrowRecordService borrowRecordService;
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE;

    @Autowired
    public BorrowRecordController(BorrowRecordService borrowRecordService) {
        this.borrowRecordService = borrowRecordService;
    }

    @PostMapping("/borrow")
    public ResponseEntity<Map<String, Object>> borrowBook(@RequestBody BorrowRequest request) {
        try {
            BorrowRecord record = borrowRecordService.borrowBook(request);
            return new ResponseEntity<>(convertToMap(record), HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Using a specific status code for bad request/business logic error
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/return")
    public ResponseEntity<Map<String, Object>> returnBook(@RequestBody BorrowRequest request) {
        try {
            BorrowRecord record = borrowRecordService.returnBook(request.getBookId(), request.getUserId());
            return ResponseEntity.ok(convertToMap(record));
        } catch (RuntimeException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user/{userId}/active")
    public ResponseEntity<?> getActiveBorrows(@PathVariable Long userId) {
        try {
            List<Map<String, Object>> records = borrowRecordService.getActiveBorrowsByUser(userId).stream()
                    .map(this::convertToMap)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(records);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.NOT_FOUND);
        }
    }

    private Map<String, Object> convertToMap(BorrowRecord record) {
        return Map.of(
                "id", record.getId(),
                "bookId", record.getBookId(),
                "userId", record.getUserId(),
                "borrowDate", record.getBorrowDate().format(formatter),
                "returnDate", record.getReturnDate() != null ? record.getReturnDate().format(formatter) : "N/A");
    }
}
