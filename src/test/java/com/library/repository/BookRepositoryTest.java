package com.library.repository;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration (slice) tests for BookRepository using @DataJpaTest.
 * FIX: Correctly labelled as integration/slice tests — @DataJpaTest boots
 * a real Spring application context (H2 in-memory), not pure unit tests.
 */
@DataJpaTest
@DisplayName("BookRepository Tests")
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author1;
    private Author author2;
    private Book savedBook;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        author1 = authorRepository.save(new Author("George Orwell", "British", 1903, "orwell@test.com", "Novelist"));
        author2 = authorRepository.save(new Author("J.K. Rowling", "British", 1965, "jkr@test.com", "Fantasy author"));

        savedBook = bookRepository.save(
                new Book("1984", "Dystopian Fiction", 1949, "ISBN-001",
                        "A classic dystopian novel", new BigDecimal("12.99"), author1)
        );
    }

    @Test
    @DisplayName("Save and retrieve book by ID")
    void testSaveAndFindById() {
        Optional<Book> found = bookRepository.findById(savedBook.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("1984");
        assertThat(found.get().getGenre()).isEqualTo("Dystopian Fiction");
    }

    @Test
    @DisplayName("Find all books")
    void testFindAll() {
        bookRepository.save(new Book("Animal Farm", "Satire", 1945, "ISBN-002",
                "Political allegory", new BigDecimal("9.99"), author1));
        List<Book> books = bookRepository.findAll();
        assertThat(books).hasSize(2);
    }

    @Test
    @DisplayName("Find book by ISBN")
    void testFindByIsbn() {
        Optional<Book> found = bookRepository.findByIsbn("ISBN-001");
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Find by ISBN returns empty for unknown ISBN")
    void testFindByIsbnNotFound() {
        Optional<Book> found = bookRepository.findByIsbn("UNKNOWN-ISBN");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Find books by genre")
    void testFindByGenre() {
        bookRepository.save(new Book("Animal Farm", "Satire", 1945, "ISBN-002",
                "Political allegory", new BigDecimal("9.99"), author1));
        List<Book> dystopian = bookRepository.findByGenre("Dystopian Fiction");
        assertThat(dystopian).hasSize(1);
        assertThat(dystopian.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Find books by author ID")
    void testFindByAuthorId() {
        bookRepository.save(new Book("Harry Potter", "Fantasy", 1997, "ISBN-003",
                "Wizard school", new BigDecimal("14.99"), author2));
        List<Book> orwellBooks = bookRepository.findByAuthorId(author1.getId());
        assertThat(orwellBooks).hasSize(1);
        assertThat(orwellBooks.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Find books by title keyword (case-insensitive)")
    void testFindByTitleContainingIgnoreCase() {
        List<Book> result = bookRepository.findByTitleContainingIgnoreCase("1984");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Custom JPQL inner join: findBooksWithAuthorDetails")
    void testFindBooksWithAuthorDetails() {
        bookRepository.save(new Book("Harry Potter", "Fantasy", 1997, "ISBN-003",
                "Wizard school", new BigDecimal("14.99"), author2));

        List<BookAuthorDTO> results = bookRepository.findBooksWithAuthorDetails();
        // Should return 2 rows (both books have authors)
        assertThat(results).hasSize(2);

        // FIX: Use named DTO properties — no fragile positional index access
        BookAuthorDTO first = results.get(0);
        assertThat(first.getTitle()).isNotNull();
        assertThat(first.getAuthorName()).isNotNull();
        assertThat(first.getNationality()).isNotNull();
        assertThat(first.getPrice()).isGreaterThan(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("Update book details")
    void testUpdateBook() {
        savedBook.setTitle("Nineteen Eighty-Four");
        Book updated = bookRepository.save(savedBook);
        assertThat(updated.getTitle()).isEqualTo("Nineteen Eighty-Four");
    }

    @Test
    @DisplayName("Delete book removes from database")
    void testDeleteBook() {
        bookRepository.delete(savedBook);
        Optional<Book> found = bookRepository.findById(savedBook.getId());
        assertThat(found).isEmpty();
    }
}
