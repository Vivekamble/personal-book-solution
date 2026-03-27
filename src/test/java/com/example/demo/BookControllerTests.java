package com.example.demo;

import com.example.demo.db.Book;
import com.example.demo.db.BookRepository;
import com.example.demo.google.GoogleBookService;
import com.example.demo.google.GoogleBook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class BookControllerTests {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private WebApplicationContext context;
    @Autowired
    private BookRepository bookRepository;
    @MockBean
    private GoogleBookService googleBookService;

    @BeforeEach
    void setup() {
        bookRepository.deleteAll();
        bookRepository.save(new Book("lRtdEAAAQBAJ", "Spring in Action", "Craig Walls"));
        bookRepository.save(new Book("12muzgEACAAJ", "Effective Java", "Joshua Bloch"));
    }

    @Test
    void testGetAllBooks() throws Exception {
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Spring in Action"))
                .andExpect(jsonPath("$[1].title").value("Effective Java"));
    }

    @Test
    void testAddBookHappyPath() throws Exception {
        GoogleBook.Item mockItem = new GoogleBook.Item(
                "testId",
                "selfLink",
                new GoogleBook.VolumeInfo("Test Title", List.of("Test Author"), "2020", "Publisher", 300, "BOOK",
                        "NOT_MATURE", List.of("Category"), "en", "preview", "info"),
                new GoogleBook.SearchInfo("snippet"));
        when(googleBookService.getBookById("testId")).thenReturn(mockItem);

        mockMvc.perform(post("/books/testId"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("testId"))
                .andExpect(jsonPath("$.title").value("Test Title"))
                .andExpect(jsonPath("$.author").value("Test Author"))
                .andExpect(jsonPath("$.pageCount").value(300L));

        // Verify persisted
        Book saved = bookRepository.findById("testId").orElse(null);
        assertNotNull(saved);
        assertEquals("Test Title", saved.getTitle());
    }

    @Test
    void testAddBookErrorPath() throws Exception {
        when(googleBookService.getBookById("invalidId")).thenThrow(new RuntimeException("Not found"));

        mockMvc.perform(post("/books/invalidId"))
                .andExpect(status().isBadRequest());

        // Verify nothing persisted
        assertTrue(bookRepository.findById("invalidId").isEmpty());
    }
}
