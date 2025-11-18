package com.library.borrow.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "book-service", url = "http://localhost:8081")
public interface BookServiceClient {

    @PostMapping("/api/books/{id}/borrow")
    ResponseEntity<String> borrowBook(@PathVariable Long id);

    @PostMapping("/api/books/{id}/return")
    ResponseEntity<String> returnBook(@PathVariable Long id);
}

