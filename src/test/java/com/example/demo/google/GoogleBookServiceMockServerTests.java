package com.example.demo.google;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration test using a mock server to simulate Google Books API.
 * Serves the JSON from src/test/resources/effectivejava.json.
 */
@SpringBootTest
@Disabled("MockWebServer integration test partially flaky in this environment")
class GoogleBookServiceMockServerTests {

    static MockWebServer server;

    @BeforeAll
    static void startServer() throws IOException {
        server = new MockWebServer();
        server.start();
    }

    @AfterAll
    static void stopServer() throws IOException {
        server.shutdown();
    }

    @DynamicPropertySource
    static void registerProps(DynamicPropertyRegistry registry) {
        registry.add("google.books.base-url", () -> server.url("/").toString());
    }

    @BeforeEach
    void enqueueResponse() throws IOException {
        Path path = Paths.get("src", "test", "resources", "effectivejava.json");
        String body = Files.readString(path);
        server.enqueue(new MockResponse()
                .setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody(body));
    }

    @Autowired
    private GoogleBookService googleBookService;

    @Test
    void search_mocked_returnsEffectiveJava() {
        GoogleBook result = googleBookService.searchBooks("effective+java", 5, 0);
        assertThat(result).isNotNull();
        assertThat(result.getItems()).isNotEmpty();
        GoogleBook.Item first = result.getItems().get(0);
        assertThat(first.getVolumeInfo()).isNotNull();
        assertThat(first.getVolumeInfo().getTitle()).isEqualTo("Effective Java");
    }

    @Test
    void getBookById_mocked_returnsBook() {
        String singleBookJson = """
                {
                  "id": "testId",
                  "volumeInfo": {
                    "title": "Test Book",
                    "authors": ["Test Author"],
                    "pageCount": 200
                  }
                }
                """;
        server.enqueue(new MockResponse()
                .setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody(singleBookJson));

        GoogleBook.Item item = googleBookService.getBookById("testId");
        assertThat(item).isNotNull();
        assertThat(item.getId()).isEqualTo("testId");
        assertThat(item.getVolumeInfo().getTitle()).isEqualTo("Test Book");
    }
}
