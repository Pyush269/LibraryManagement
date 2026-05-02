package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Author entity, extending JpaRepository
 * to inherit standard CRUD operations.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Find authors by nationality.
     */
    List<Author> findByNationality(String nationality);

    /**
     * Find authors whose name contains the given keyword (case-insensitive).
     */
    List<Author> findByNameContainingIgnoreCase(String name);

    /**
     * Find an author by their unique email address.
     */
    Optional<Author> findByEmail(String email);

    /**
     * Custom JPQL query: fetch all authors who have at least one book,
     * returning name, nationality, and number of books.
     */
    @Query("SELECT a.name, a.nationality, COUNT(b) FROM Author a INNER JOIN a.books b GROUP BY a.id, a.name, a.nationality")
    List<Object[]> findAuthorsWithBookCount();
}
