package com.library.repository;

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
 * Integration (slice) tests for AuthorRepository using @DataJpaTest.
 * FIX: Correctly labelled as integration/slice tests — @DataJpaTest boots
 * a real Spring application context (H2 in-memory), not pure unit tests.
 */
@DataJpaTest
@DisplayName("AuthorRepository Tests")
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        savedAuthor = authorRepository.save(
                new Author("George Orwell", "British", 1903, "george@test.com", "Famous English novelist")
        );
    }

    @Test
    @DisplayName("Save and find author by ID")
    void testSaveAndFindById() {
        Optional<Author> found = authorRepository.findById(savedAuthor.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("George Orwell");
        assertThat(found.get().getNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("Find all authors")
    void testFindAll() {
        authorRepository.save(new Author("J.K. Rowling", "British", 1965, "jkr@test.com", "Harry Potter author"));
        List<Author> authors = authorRepository.findAll();
        assertThat(authors).hasSize(2);
    }

    @Test
    @DisplayName("Find author by email")
    void testFindByEmail() {
        Optional<Author> found = authorRepository.findByEmail("george@test.com");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("Find by email returns empty for unknown email")
    void testFindByEmailNotFound() {
        Optional<Author> found = authorRepository.findByEmail("unknown@test.com");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Find authors by nationality")
    void testFindByNationality() {
        authorRepository.save(new Author("Haruki Murakami", "Japanese", 1949, "murakami@test.com", "Japanese novelist"));
        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(1);
        assertThat(british.get(0).getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("Find authors by name (case-insensitive)")
    void testFindByNameContainingIgnoreCase() {
        List<Author> result = authorRepository.findByNameContainingIgnoreCase("orwell");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("Custom query: find authors with book count (inner join)")
    void testFindAuthorsWithBookCount() {
        Book book = new Book("1984", "Dystopian", 1949, "ISBN-001", "Classic novel",
                new BigDecimal("12.99"), savedAuthor);
        bookRepository.save(book);

        List<Object[]> results = authorRepository.findAuthorsWithBookCount();
        assertThat(results).hasSize(1);
        Object[] row = results.get(0);
        assertThat(row[0]).isEqualTo("George Orwell");
        assertThat(((Long) row[2]).intValue()).isEqualTo(1);
    }

    @Test
    @DisplayName("Delete author removes from database")
    void testDeleteAuthor() {
        authorRepository.delete(savedAuthor);
        Optional<Author> found = authorRepository.findById(savedAuthor.getId());
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Update author details")
    void testUpdateAuthor() {
        savedAuthor.setNationality("English");
        Author updated = authorRepository.save(savedAuthor);
        assertThat(updated.getNationality()).isEqualTo("English");
    }
}
