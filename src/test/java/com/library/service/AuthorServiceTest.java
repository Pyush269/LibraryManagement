package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AuthorServiceImpl using Mockito (no Spring context loaded).
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("AuthorService Unit Tests")
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "British", 1903, "george@test.com", "Famous novelist");
        author.setId(1L);
    }

    @Test
    @DisplayName("getAllAuthors returns list of all authors")
    void testGetAllAuthors() {
        Author author2 = new Author("J.K. Rowling", "British", 1965, "jkr@test.com", "Fantasy author");
        author2.setId(2L);
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author, author2));

        List<Author> result = authorService.getAllAuthors();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getName()).isEqualTo("George Orwell");
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getAuthorById returns author when found")
    void testGetAuthorByIdSuccess() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Author result = authorService.getAuthorById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("George Orwell");
        verify(authorRepository).findById(1L);
    }

    @Test
    @DisplayName("getAuthorById throws RuntimeException when not found")
    void testGetAuthorByIdNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.getAuthorById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("saveAuthor saves and returns new author")
    void testSaveAuthorSuccess() {
        when(authorRepository.findByEmail(author.getEmail())).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        Author saved = authorService.saveAuthor(author);

        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo("George Orwell");
        verify(authorRepository).save(author);
    }

    @Test
    @DisplayName("saveAuthor throws DataIntegrityViolationException for duplicate email")
    void testSaveAuthorDuplicateEmail() {
        when(authorRepository.findByEmail(author.getEmail())).thenReturn(Optional.of(author));

        assertThatThrownBy(() -> authorService.saveAuthor(author))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("george@test.com");

        verify(authorRepository, never()).save(any());
    }

    @Test
    @DisplayName("updateAuthor updates and returns author")
    void testUpdateAuthorSuccess() {
        Author updated = new Author("George Orwell Updated", "British", 1903, "george@test.com", "Updated bio");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        // Same email — no duplicate-check branch triggered, so no findByEmail stub needed
        when(authorRepository.save(any(Author.class))).thenReturn(updated);

        Author result = authorService.updateAuthor(1L, updated);

        assertThat(result.getName()).isEqualTo("George Orwell Updated");
        verify(authorRepository).save(any(Author.class));
    }

    @Test
    @DisplayName("searchByName delegates to repository")
    void testSearchByName() {
        when(authorRepository.findByNameContainingIgnoreCase("orwell")).thenReturn(List.of(author));

        List<Author> result = authorService.searchByName("orwell");

        assertThat(result).hasSize(1);
        verify(authorRepository).findByNameContainingIgnoreCase("orwell");
    }

    @Test
    @DisplayName("existsByEmail returns true when author with email exists")
    void testExistsByEmailTrue() {
        when(authorRepository.findByEmail("george@test.com")).thenReturn(Optional.of(author));

        boolean exists = authorService.existsByEmail("george@test.com");

        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("existsByEmail returns false when no author with email exists")
    void testExistsByEmailFalse() {
        when(authorRepository.findByEmail("nobody@test.com")).thenReturn(Optional.empty());

        boolean exists = authorService.existsByEmail("nobody@test.com");

        assertThat(exists).isFalse();
    }
}
