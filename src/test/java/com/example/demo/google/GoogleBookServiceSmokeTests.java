package com.example.demo.google;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Smoke test: Calls the real Google Books API. Intended for CI smoke, may be
 * flaky without network.
 */
@SpringBootTest
class GoogleBookServiceSmokeTests {

    @Autowired
    private GoogleBookService googleBookService;

    @Disabled("May be quota-limited when calling real Google API")
    @Test
    void search_effectiveJava_returnsStructuredResults() {
        GoogleBook result = googleBookService.searchBooks("effective+java", 5, 0);
        assertThat(result).isNotNull();
        assertThat(result.getKind()).isEqualTo("books#volumes");
        assertThat(result.getTotalItems()).isGreaterThan(0);
        assertThat(result.getItems()).isNotNull();
        assertThat(result.getItems()).isNotEmpty();

        GoogleBook.Item first = result.getItems().get(0);
        assertThat(first.getId()).isNotBlank();
        assertThat(first.getSelfLink()).isNotBlank();
        assertThat(first.getVolumeInfo()).isNotNull();
        assertThat(first.getVolumeInfo().getTitle()).isEqualTo("Effective Java");
        assertThat(first.getVolumeInfo().getAuthors()).isNotNull();
        assertThat(first.getVolumeInfo().getLanguage()).isNotNull();
        assertThat(first.getSearchInfo()).isNotNull();
        assertThat(first.getSearchInfo().getTextSnippet()).isNotNull();
    }
}
