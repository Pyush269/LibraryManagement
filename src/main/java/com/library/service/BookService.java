package com.library.service;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Book;

import java.util.List;

/**
 * Service interface for Book business logic.
 * FIX: getBooksWithAuthorDetails() now returns List<BookAuthorDTO> (type-safe)
 * instead of the previous raw List<Object[]>.
 */
public interface BookService {

    List<Book> getAllBooks();

    Book getBookById(Long id);

    Book saveBook(Book book);

    Book updateBook(Long id, Book updatedBook);

    void deleteBook(Long id);

    List<Book> getBooksByAuthor(Long authorId);

    /**
     * FIX: Returns typed DTO list instead of raw Object[].
     */
    List<BookAuthorDTO> getBooksWithAuthorDetails();

    boolean existsByIsbn(String isbn);
}
