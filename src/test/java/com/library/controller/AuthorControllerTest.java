package com.library.controller;

import com.library.entity.Author;
import com.library.exception.EntityNotFoundException;
import com.library.service.AuthorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller layer tests for AuthorController using @WebMvcTest.
 */
@WebMvcTest(AuthorController.class)
@DisplayName("AuthorController Tests")
class AuthorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthorService authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "British", 1903, "orwell@test.com", "Novelist");
        author.setId(1L);
    }

    @Test
    @DisplayName("GET /authors returns 200 OK and renders author-list view")
    void testListAuthors_returns200() throws Exception {
        when(authorService.getAllAuthors()).thenReturn(List.of(author));

        mockMvc.perform(get("/authors"))
                .andExpect(status().isOk())
                .andExpect(view().name("author-list"))
                .andExpect(model().attributeExists("authors"));
    }

    @Test
    @DisplayName("GET /authors/new returns 200 OK and renders author-form with empty author")
    void testShowCreateForm_returns200() throws Exception {
        mockMvc.perform(get("/authors/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("author-form"))
                .andExpect(model().attributeExists("author"));
    }

    @Test
    @DisplayName("GET /authors/edit/{id} returns 200 for existing author")
    void testShowEditForm_existingAuthor_returns200() throws Exception {
        when(authorService.getAuthorById(1L)).thenReturn(author);

        mockMvc.perform(get("/authors/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("author-form"))
                .andExpect(model().attributeExists("author"));
    }

    @Test
    @DisplayName("GET /authors/edit/{id} redirects when author not found")
    void testShowEditForm_notFound_redirects() throws Exception {
        when(authorService.getAuthorById(99L))
                .thenThrow(new EntityNotFoundException("Author", 99L));

        mockMvc.perform(get("/authors/edit/99"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));
    }

    @Test
    @DisplayName("POST /authors/new with validation errors returns form")
    void testCreateAuthor_validationErrors_returnsForm() throws Exception {
        // Empty name — should fail @NotBlank validation
        mockMvc.perform(post("/authors/new")
                        .param("name", "")
                        .param("nationality", "British")
                        .param("birthYear", "1903")
                        .param("email", "orwell@test.com"))
                .andExpect(status().isOk())
                .andExpect(view().name("author-form"));

        verify(authorService, never()).saveAuthor(any());
    }

    @Test
    @DisplayName("POST /authors/new with valid data redirects to /authors")
    void testCreateAuthor_validData_redirects() throws Exception {
        when(authorService.saveAuthor(any(Author.class))).thenReturn(author);

        mockMvc.perform(post("/authors/new")
                        .param("name", "George Orwell")
                        .param("nationality", "British")
                        .param("birthYear", "1903")
                        .param("email", "orwell@test.com")
                        .param("biography", "English novelist"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));
    }

    @Test
    @DisplayName("GET /authors/{id} returns author detail view for valid ID")
    void testViewAuthor_validId_returns200() throws Exception {
        when(authorService.getAuthorById(1L)).thenReturn(author);

        mockMvc.perform(get("/authors/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("author-detail"))
                .andExpect(model().attributeExists("author"));
    }

    @Test
    @DisplayName("GET /authors/{id} redirects when author not found")
    void testViewAuthor_notFound_redirects() throws Exception {
        when(authorService.getAuthorById(999L))
                .thenThrow(new EntityNotFoundException("Author", 999L));

        mockMvc.perform(get("/authors/999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));
    }
}
