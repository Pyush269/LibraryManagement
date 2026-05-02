package com.library.service;

import com.library.entity.Author;

import java.util.List;

/**
 * Service interface for Author business logic.
 */
public interface AuthorService {

    List<Author> getAllAuthors();

    Author getAuthorById(Long id);

    Author saveAuthor(Author author);

    Author updateAuthor(Long id, Author updatedAuthor);

    void deleteAuthor(Long id);

    List<Author> searchByName(String name);

    List<Object[]> getAuthorsWithBookCount();

    boolean existsByEmail(String email);
}
