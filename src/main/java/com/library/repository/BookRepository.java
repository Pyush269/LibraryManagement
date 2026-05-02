package com.library.repository;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Book entity.
 * Extends JpaRepository for standard CRUD operations and includes
 * custom query methods.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Find all books of a specific genre.
     */
    List<Book> findByGenre(String genre);

    /**
     * Find books by author ID.
     */
    List<Book> findByAuthorId(Long authorId);

    /**
     * Find a book by its unique ISBN.
     */
    Optional<Book> findByIsbn(String isbn);

    /**
     * Find books whose title contains a keyword (case-insensitive).
     */
    List<Book> findByTitleContainingIgnoreCase(String keyword);

    /**
     * Custom JPQL Inner Join Query using a typed DTO (BookAuthorDTO) instead of Object[].
     *
     * FIX: Changed return type from List<Object[]> to List<BookAuthorDTO>.
     * Benefits:
     *   - Compile-time type safety (no positional index bugs)
     *   - JSP accesses named properties: ${item.title}, ${item.authorName}
     *   - If columns change, compiler catches it immediately
     *
     * The JPQL "new" constructor expression maps directly to BookAuthorDTO's constructor.
     */
    @Query("SELECT new com.library.dto.BookAuthorDTO(" +
           "b.title, b.genre, b.publishedYear, b.isbn, b.price, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "ORDER BY a.name, b.title")
    List<BookAuthorDTO> findBooksWithAuthorDetails();
}
