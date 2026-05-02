package com.library.service;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Book;
import com.library.exception.EntityNotFoundException;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service implementation for Book business logic.
 *
 * FIXES APPLIED:
 *  1. Throws EntityNotFoundException instead of raw RuntimeException.
 *  2. getBooksWithAuthorDetails() returns List<BookAuthorDTO> (type-safe).
 */
@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                // FIX: throws typed EntityNotFoundException, not raw RuntimeException
                .orElseThrow(() -> new EntityNotFoundException("Book", id));
    }

    @Override
    public Book saveBook(Book book) {
        // Check for duplicate ISBN
        if (bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            throw new DataIntegrityViolationException(
                    "A book with ISBN '" + book.getIsbn() + "' already exists.");
        }
        // Validate the author exists (will throw EntityNotFoundException if not)
        authorService.getAuthorById(book.getAuthor().getId());
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, Book updatedBook) {
        Book existing = getBookById(id);

        // If ISBN is changing, check for duplicates across other books
        if (!existing.getIsbn().equals(updatedBook.getIsbn())) {
            bookRepository.findByIsbn(updatedBook.getIsbn()).ifPresent(b -> {
                throw new DataIntegrityViolationException(
                        "ISBN '" + updatedBook.getIsbn() + "' is already in use by another book.");
            });
        }

        // Validate new author exists
        authorService.getAuthorById(updatedBook.getAuthor().getId());

        existing.setTitle(updatedBook.getTitle());
        existing.setGenre(updatedBook.getGenre());
        existing.setPublishedYear(updatedBook.getPublishedYear());
        existing.setIsbn(updatedBook.getIsbn());
        existing.setDescription(updatedBook.getDescription());
        existing.setPrice(updatedBook.getPrice());
        existing.setAuthor(updatedBook.getAuthor());

        return bookRepository.save(existing);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    /**
     * FIX: Returns typed List<BookAuthorDTO> instead of raw List<Object[]>.
     */
    @Override
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> getBooksWithAuthorDetails() {
        return bookRepository.findBooksWithAuthorDetails();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn).isPresent();
    }
}
