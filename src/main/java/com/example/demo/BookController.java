package com.example.demo;

import com.example.demo.db.Book;
import com.example.demo.db.BookRepository;
import com.example.demo.google.GoogleBook;
import com.example.demo.google.GoogleBookService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
public class BookController {
    private final BookRepository bookRepository;
    private final GoogleBookService googleBookService;

    @Autowired
    public BookController(BookRepository bookRepository, GoogleBookService googleBookService) {
        this.bookRepository = bookRepository;
        this.googleBookService = googleBookService;
    }

    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @GetMapping("/google")
    public GoogleBook searchGoogleBooks(@RequestParam("q") String query,
            @RequestParam(value = "maxResults", required = false) Integer maxResults,
            @RequestParam(value = "startIndex", required = false) Integer startIndex) {
        return googleBookService.searchBooks(query, maxResults, startIndex);
    }

    @PostMapping("/books/{googleId}")
    public ResponseEntity<Book> addBook(@PathVariable String googleId) {
        try {
            GoogleBook.Item item = googleBookService.getBookById(googleId);
            if (item == null || item.getVolumeInfo() == null || item.getVolumeInfo().getTitle() == null) {
                return ResponseEntity.badRequest().build();
            }
            String title = item.getVolumeInfo().getTitle();
            String author = item.getVolumeInfo().getAuthors() != null && !item.getVolumeInfo().getAuthors().isEmpty()
                    ? item.getVolumeInfo().getAuthors().get(0)
                    : "Unknown";
            Integer pageCount = item.getVolumeInfo().getPageCount();
            Book book = new Book(item.getId(), title, author, pageCount != null ? pageCount.longValue() : null);
            Book saved = bookRepository.save(book);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
