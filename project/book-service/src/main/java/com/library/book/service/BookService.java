package com.library.book.service;

import com.library.book.dto.BookDTO;
import com.library.book.entity.Book;
import com.library.book.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookDTO createBook(BookDTO bookDTO) {
        Book book = new Book(bookDTO.getTitle(), bookDTO.getAuthor(),
                            bookDTO.getIsbn(), bookDTO.getTotalCopies());
        Book savedBook = bookRepository.save(book);
        return convertToDTO(savedBook);
    }

    public Optional<BookDTO> getBookById(Long id) {
        return bookRepository.findById(id).map(this::convertToDTO);
    }

    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public BookDTO updateBook(Long id, BookDTO bookDTO) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isPresent()) {
            Book existingBook = book.get();
            existingBook.setTitle(bookDTO.getTitle());
            existingBook.setAuthor(bookDTO.getAuthor());
            existingBook.setTotalCopies(bookDTO.getTotalCopies());
            existingBook.setAvailableCopies(bookDTO.getAvailableCopies());
            Book updatedBook = bookRepository.save(existingBook);
            return convertToDTO(updatedBook);
        }
        return null;
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public boolean borrowBook(Long bookId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent() && book.get().getAvailableCopies() > 0) {
            Book existingBook = book.get();
            existingBook.setAvailableCopies(existingBook.getAvailableCopies() - 1);
            bookRepository.save(existingBook);
            return true;
        }
        return false;
    }

    public boolean returnBook(Long bookId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent() && book.get().getAvailableCopies() < book.get().getTotalCopies()) {
            Book existingBook = book.get();
            existingBook.setAvailableCopies(existingBook.getAvailableCopies() + 1);
            bookRepository.save(existingBook);
            return true;
        }
        return false;
    }

    private BookDTO convertToDTO(Book book) {
        return new BookDTO(book.getId(), book.getTitle(), book.getAuthor(),
                          book.getIsbn(), book.getTotalCopies(), book.getAvailableCopies());
    }
}

