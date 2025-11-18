package com.library.borrow.controller;

import com.library.borrow.dto.BorrowRecordDTO;
import com.library.borrow.dto.BorrowRequest;
import com.library.borrow.service.BorrowRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/borrows")
public class BorrowRecordController {

    private final BorrowRecordService borrowRecordService;

    public BorrowRecordController(BorrowRecordService borrowRecordService) {
        this.borrowRecordService = borrowRecordService;
    }

    @PostMapping
    public ResponseEntity<BorrowRecordDTO> borrowBook(@RequestBody BorrowRequest request) {
        try {
            BorrowRecordDTO record = borrowRecordService.borrowBook(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(record);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<BorrowRecordDTO> returnBook(@PathVariable Long id) {
        BorrowRecordDTO record = borrowRecordService.returnBook(id);
        if (record != null) {
            return ResponseEntity.ok(record);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowRecordDTO> getBorrowRecord(@PathVariable Long id) {
        Optional<BorrowRecordDTO> record = borrowRecordService.getBorrowRecordById(id);
        return record.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<BorrowRecordDTO>> getAllBorrowRecords() {
        List<BorrowRecordDTO> records = borrowRecordService.getAllBorrowRecords();
        return ResponseEntity.ok(records);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BorrowRecordDTO>> getUserBorrowHistory(@PathVariable Long userId) {
        List<BorrowRecordDTO> records = borrowRecordService.getUserBorrowHistory(userId);
        return ResponseEntity.ok(records);
    }

    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<BorrowRecordDTO>> getUserActiveBorrows(@PathVariable Long userId) {
        List<BorrowRecordDTO> records = borrowRecordService.getUserActiveBorrows(userId);
        return ResponseEntity.ok(records);
    }
}

