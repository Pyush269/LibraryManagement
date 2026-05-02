package com.library.controller;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.exception.EntityNotFoundException;
import com.library.service.AuthorService;
import com.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for Book-related HTTP requests.
 *
 * FIXES APPLIED:
 *  1. Null-author guard — prevents NPE when no author is selected in the form.
 *  2. Catches EntityNotFoundException (typed) instead of raw RuntimeException.
 *  3. joinData is now List<BookAuthorDTO> (type-safe, no positional indexing).
 */
@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    @Autowired
    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    /**
     * GET /books — List all books.
     */
    @GetMapping
    public String listBooks(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        model.addAttribute("pageTitle", "All Books");
        return "book-list";
    }

    /**
     * GET /books/join — Display inner join result using typed DTO.
     * FIX: joinData is now List<BookAuthorDTO> — JSP uses ${item.title} not ${row[0]}.
     */
    @GetMapping("/join")
    public String showJoinView(Model model) {
        List<BookAuthorDTO> joinData = bookService.getBooksWithAuthorDetails();
        model.addAttribute("joinData", joinData);
        model.addAttribute("pageTitle", "Books with Author Details (Inner Join)");
        return "book-join";
    }

    /**
     * GET /books/new — Show form to add a new book.
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("pageTitle", "Add New Book");
        model.addAttribute("formAction", "/books/new");
        return "book-form";
    }

    /**
     * POST /books/new — Handle form submission to create a new book.
     *
     * FIX: Explicit null-author guard added to prevent NullPointerException
     * when no author is selected from the dropdown. Returns a user-friendly
     * validation error instead of a server-side crash.
     */
    @PostMapping("/new")
    public String createBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            model.addAttribute("formAction", "/books/new");
            return "book-form";
        }

        // FIX: Null-author guard — prevents NPE in saveBook() if no author selected
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            model.addAttribute("errorMessage", "Please select an author for this book.");
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            model.addAttribute("formAction", "/books/new");
            return "book-form";
        }

        try {
            // Resolve the full Author entity from the ID submitted by the form
            Author author = authorService.getAuthorById(book.getAuthor().getId());
            book.setAuthor(author);
            bookService.saveBook(book);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Book '" + book.getTitle() + "' created successfully!");
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            model.addAttribute("formAction", "/books/new");
            return "book-form";
        } catch (EntityNotFoundException e) {
            // FIX: Typed catch — catches only EntityNotFoundException, not all RuntimeExceptions
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            model.addAttribute("formAction", "/books/new");
            return "book-form";
        }
    }

    /**
     * GET /books/edit/{id} — Show form to edit an existing book.
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.getBookById(id);
            model.addAttribute("book", book);
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            model.addAttribute("formAction", "/books/edit/" + id);
            return "book-form";
        } catch (EntityNotFoundException e) {
            // FIX: Typed catch instead of broad RuntimeException
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        }
    }

    /**
     * POST /books/edit/{id} — Handle update form submission.
     */
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            model.addAttribute("formAction", "/books/edit/" + id);
            return "book-form";
        }

        // FIX: Null-author guard on update as well
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            model.addAttribute("errorMessage", "Please select an author for this book.");
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            model.addAttribute("formAction", "/books/edit/" + id);
            return "book-form";
        }

        try {
            Author author = authorService.getAuthorById(book.getAuthor().getId());
            book.setAuthor(author);
            bookService.updateBook(id, book);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            model.addAttribute("formAction", "/books/edit/" + id);
            return "book-form";
        } catch (EntityNotFoundException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            model.addAttribute("formAction", "/books/edit/" + id);
            return "book-form";
        }
    }
}
