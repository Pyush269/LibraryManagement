package com.library.service;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.exception.EntityNotFoundException;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookServiceImpl using Mockito (no Spring context loaded).
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("BookService Unit Tests")
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorService authorService;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "British", 1903, "george@test.com", "Novelist");
        author.setId(1L);

        book = new Book("1984", "Dystopian Fiction", 1949, "ISBN-001",
                "A classic dystopian novel", new BigDecimal("12.99"), author);
        book.setId(1L);
    }

    @Test
    @DisplayName("getAllBooks returns list of all books")
    void testGetAllBooks() {
        Book book2 = new Book("Animal Farm", "Satire", 1945, "ISBN-002",
                "Political allegory", new BigDecimal("9.99"), author);
        book2.setId(2L);
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book, book2));

        List<Book> result = bookService.getAllBooks();

        assertThat(result).hasSize(2);
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getBookById returns book when found")
    void testGetBookByIdSuccess() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("1984");
        verify(bookRepository).findById(1L);
    }

    @Test
    @DisplayName("getBookById throws RuntimeException when not found")
    void testGetBookByIdNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getBookById(99L))
                // FIX: now asserts specific EntityNotFoundException, not raw RuntimeException
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("saveBook saves new book when ISBN is unique")
    void testSaveBookSuccess() {
        when(bookRepository.findByIsbn("ISBN-001")).thenReturn(Optional.empty());
        when(authorService.getAuthorById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book saved = bookService.saveBook(book);

        assertThat(saved).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("1984");
        verify(bookRepository).save(book);
    }

    @Test
    @DisplayName("saveBook throws DataIntegrityViolationException for duplicate ISBN")
    void testSaveBookDuplicateIsbn() {
        when(bookRepository.findByIsbn("ISBN-001")).thenReturn(Optional.of(book));

        assertThatThrownBy(() -> bookService.saveBook(book))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("ISBN-001");

        verify(bookRepository, never()).save(any());
    }

    @Test
    @DisplayName("updateBook updates and returns modified book")
    void testUpdateBookSuccess() {
        Book updatedBook = new Book("Nineteen Eighty-Four", "Dystopian Fiction", 1949,
                "ISBN-001", "Updated desc", new BigDecimal("15.99"), author);
        updatedBook.setId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(authorService.getAuthorById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenReturn(updatedBook);

        Book result = bookService.updateBook(1L, updatedBook);

        assertThat(result.getTitle()).isEqualTo("Nineteen Eighty-Four");
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    @DisplayName("getBooksByAuthor delegates to repository")
    void testGetBooksByAuthor() {
        when(bookRepository.findByAuthorId(1L)).thenReturn(List.of(book));

        List<Book> result = bookService.getBooksByAuthor(1L);

        assertThat(result).hasSize(1);
        verify(bookRepository).findByAuthorId(1L);
    }

    @Test
    @DisplayName("getBooksWithAuthorDetails returns typed DTO list")
    void testGetBooksWithAuthorDetails() {
        // FIX: Now uses typed BookAuthorDTO instead of raw Object[]
        // No @SuppressWarnings needed — fully type-safe
        BookAuthorDTO dto = new BookAuthorDTO(
                "1984", "Dystopian Fiction", 1949,
                "ISBN-001", new BigDecimal("12.99"), "George Orwell", "British");
        when(bookRepository.findBooksWithAuthorDetails()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.getBooksWithAuthorDetails();

        assertThat(result).hasSize(1);
        // FIX: Accessing named property, not fragile positional index
        assertThat(result.get(0).getTitle()).isEqualTo("1984");
        assertThat(result.get(0).getAuthorName()).isEqualTo("George Orwell");
        assertThat(result.get(0).getPrice()).isEqualByComparingTo(new BigDecimal("12.99"));
        verify(bookRepository).findBooksWithAuthorDetails();
    }

    @Test
    @DisplayName("existsByIsbn returns true when book with ISBN exists")
    void testExistsByIsbnTrue() {
        when(bookRepository.findByIsbn("ISBN-001")).thenReturn(Optional.of(book));

        boolean exists = bookService.existsByIsbn("ISBN-001");

        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("existsByIsbn returns false for unknown ISBN")
    void testExistsByIsbnFalse() {
        when(bookRepository.findByIsbn("UNKNOWN")).thenReturn(Optional.empty());

        boolean exists = bookService.existsByIsbn("UNKNOWN");

        assertThat(exists).isFalse();
    }
}
