package com.library.borrow.service;

import com.library.borrow.client.BookServiceClient;
import com.library.borrow.client.UserServiceClient;
import com.library.borrow.dto.BorrowRecordDTO;
import com.library.borrow.dto.BorrowRequest;
import com.library.borrow.entity.BorrowRecord;
import com.library.borrow.repository.BorrowRecordRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BorrowRecordService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookServiceClient bookServiceClient;
    private final UserServiceClient userServiceClient;

    public BorrowRecordService(BorrowRecordRepository borrowRecordRepository,
                             BookServiceClient bookServiceClient,
                             UserServiceClient userServiceClient) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.bookServiceClient = bookServiceClient;
        this.userServiceClient = userServiceClient;
    }

    public BorrowRecordDTO borrowBook(BorrowRequest request) {
        // Verify user exists
        userServiceClient.getUserById(request.getUserId());

        // Call book service to update availability
        bookServiceClient.borrowBook(request.getBookId());

        // Create borrow record
        BorrowRecord record = new BorrowRecord(request.getBookId(), request.getUserId());
        BorrowRecord savedRecord = borrowRecordRepository.save(record);
        return convertToDTO(savedRecord);
    }

    public BorrowRecordDTO returnBook(Long borrowRecordId) {
        Optional<BorrowRecord> record = borrowRecordRepository.findById(borrowRecordId);
        if (record.isPresent()) {
            BorrowRecord borrowRecord = record.get();

            // Call book service to update availability
            bookServiceClient.returnBook(borrowRecord.getBookId());

            // Update return date
            borrowRecord.setReturnDate(LocalDate.now());
            BorrowRecord updatedRecord = borrowRecordRepository.save(borrowRecord);
            return convertToDTO(updatedRecord);
        }
        return null;
    }

    public Optional<BorrowRecordDTO> getBorrowRecordById(Long id) {
        return borrowRecordRepository.findById(id).map(this::convertToDTO);
    }

    public List<BorrowRecordDTO> getAllBorrowRecords() {
        return borrowRecordRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<BorrowRecordDTO> getUserBorrowHistory(Long userId) {
        return borrowRecordRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<BorrowRecordDTO> getUserActiveBorrows(Long userId) {
        return borrowRecordRepository.findByUserIdAndReturnDateIsNull(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private BorrowRecordDTO convertToDTO(BorrowRecord record) {
        return new BorrowRecordDTO(record.getId(), record.getBorrowDate(),
                                   record.getReturnDate(), record.getBookId(), record.getUserId());
    }
}

