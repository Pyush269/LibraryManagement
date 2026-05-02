package com.library.controller;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.exception.EntityNotFoundException;
import com.library.service.AuthorService;
import com.library.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller layer tests for BookController using @WebMvcTest (Spring MVC slice test).
 *
 * @WebMvcTest: boots only the MVC layer — no full Spring context needed.
 * Services are mocked with @MockBean to isolate controller logic.
 */
@WebMvcTest(BookController.class)
@DisplayName("BookController Tests")
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @MockBean
    private AuthorService authorService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "British", 1903, "orwell@test.com", "Novelist");
        author.setId(1L);

        book = new Book("1984", "Dystopian Fiction", 1949, "ISBN-001",
                "A classic novel", new BigDecimal("12.99"), author);
        book.setId(1L);
    }

    @Test
    @DisplayName("GET /books returns 200 OK and renders book-list view")
    void testListBooks_returns200() throws Exception {
        when(bookService.getAllBooks()).thenReturn(List.of(book));

        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(view().name("book-list"))
                .andExpect(model().attributeExists("books"));
    }

    @Test
    @DisplayName("GET /books/new returns 200 OK and renders book-form view")
    void testShowCreateForm_returns200() throws Exception {
        when(authorService.getAllAuthors()).thenReturn(List.of(author));

        mockMvc.perform(get("/books/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("book-form"))
                .andExpect(model().attributeExists("book"))
                .andExpect(model().attributeExists("authors"));
    }

    @Test
    @DisplayName("GET /books/join returns 200 OK and renders book-join view with DTO")
    void testShowJoinView_returns200() throws Exception {
        BookAuthorDTO dto = new BookAuthorDTO("1984", "Dystopian Fiction", 1949,
                "ISBN-001", new BigDecimal("12.99"), "George Orwell", "British");
        when(bookService.getBooksWithAuthorDetails()).thenReturn(List.of(dto));

        mockMvc.perform(get("/books/join"))
                .andExpect(status().isOk())
                .andExpect(view().name("book-join"))
                .andExpect(model().attributeExists("joinData"));
    }

    @Test
    @DisplayName("GET /books/edit/{id} returns 200 OK for existing book")
    void testShowEditForm_existingBook_returns200() throws Exception {
        when(bookService.getBookById(1L)).thenReturn(book);
        when(authorService.getAllAuthors()).thenReturn(List.of(author));

        mockMvc.perform(get("/books/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("book-form"))
                .andExpect(model().attributeExists("book"));
    }

    @Test
    @DisplayName("GET /books/edit/{id} redirects for non-existent book")
    void testShowEditForm_nonExistentBook_redirects() throws Exception {
        when(bookService.getBookById(99L))
                .thenThrow(new EntityNotFoundException("Book", 99L));

        mockMvc.perform(get("/books/edit/99"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/books"));
    }

    @Test
    @DisplayName("POST /books/new with missing author ID returns form with error")
    void testCreateBook_nullAuthor_returnsFormWithError() throws Exception {
        when(authorService.getAllAuthors()).thenReturn(List.of(author));

        // Submit form without author ID — null-author guard should fire
        mockMvc.perform(post("/books/new")
                        .param("title", "My Book")
                        .param("genre", "Fiction")
                        .param("publishedYear", "2000")
                        .param("isbn", "ISBN-999")
                        .param("price", "10.00"))
                // No author.id param submitted
                .andExpect(status().isOk())
                .andExpect(view().name("book-form"));

        verify(bookService, never()).saveBook(any());
    }

    @Test
    @DisplayName("POST /books/new with valid data redirects to /books")
    void testCreateBook_validData_redirects() throws Exception {
        when(authorService.getAuthorById(1L)).thenReturn(author);
        when(authorService.getAllAuthors()).thenReturn(List.of(author));
        when(bookService.saveBook(any(Book.class))).thenReturn(book);

        mockMvc.perform(post("/books/new")
                        .param("title", "1984")
                        .param("genre", "Dystopian Fiction")
                        .param("publishedYear", "1949")
                        .param("isbn", "ISBN-001")
                        .param("price", "12.99")
                        .param("author.id", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/books"));
    }
}
