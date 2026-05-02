package com.library.service;

import com.library.entity.Author;
import com.library.exception.EntityNotFoundException;
import com.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service implementation for Author business logic.
 *
 * FIX: Throws EntityNotFoundException (typed) instead of raw RuntimeException.
 */
@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                // FIX: typed exception, not raw RuntimeException
                .orElseThrow(() -> new EntityNotFoundException("Author", id));
    }

    @Override
    public Author saveAuthor(Author author) {
        // Check for duplicate email before hitting the database
        if (authorRepository.findByEmail(author.getEmail()).isPresent()) {
            throw new DataIntegrityViolationException(
                    "An author with email '" + author.getEmail() + "' already exists.");
        }
        return authorRepository.save(author);
    }

    @Override
    public Author updateAuthor(Long id, Author updatedAuthor) {
        Author existing = getAuthorById(id);

        // Only check for duplicate email if the email address is actually changing
        if (!existing.getEmail().equalsIgnoreCase(updatedAuthor.getEmail())) {
            authorRepository.findByEmail(updatedAuthor.getEmail()).ifPresent(a -> {
                throw new DataIntegrityViolationException(
                        "Email '" + updatedAuthor.getEmail() + "' is already in use by another author.");
            });
        }

        existing.setName(updatedAuthor.getName());
        existing.setNationality(updatedAuthor.getNationality());
        existing.setBirthYear(updatedAuthor.getBirthYear());
        existing.setEmail(updatedAuthor.getEmail());
        existing.setBiography(updatedAuthor.getBiography());

        return authorRepository.save(existing);
    }

    @Override
    public void deleteAuthor(Long id) {
        Author author = getAuthorById(id);
        authorRepository.delete(author);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> searchByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Object[]> getAuthorsWithBookCount() {
        return authorRepository.findAuthorsWithBookCount();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return authorRepository.findByEmail(email).isPresent();
    }
}
