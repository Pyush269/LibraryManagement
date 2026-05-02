package com.library.controller;

import com.library.entity.Author;
import com.library.exception.EntityNotFoundException;
import com.library.service.AuthorService;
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
 * Controller for Author-related HTTP requests.
 *
 * FIX: Catches EntityNotFoundException (typed) instead of raw RuntimeException.
 * This ensures genuine unexpected errors are NOT silently swallowed.
 */
@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /**
     * GET /authors — List all authors.
     */
    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("authors", authors);
        model.addAttribute("pageTitle", "All Authors");
        return "author-list";
    }

    /**
     * GET /authors/new — Show form to create a new author.
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        model.addAttribute("formAction", "/authors/new");
        return "author-form";
    }

    /**
     * POST /authors/new — Handle form submission to create a new author.
     */
    @PostMapping("/new")
    public String createAuthor(@Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Author");
            model.addAttribute("formAction", "/authors/new");
            return "author-form";
        }
        try {
            authorService.saveAuthor(author);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Author '" + author.getName() + "' created successfully!");
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Add New Author");
            model.addAttribute("formAction", "/authors/new");
            return "author-form";
        }
    }

    /**
     * GET /authors/edit/{id} — Show form to edit an existing author.
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(id);
            model.addAttribute("author", author);
            model.addAttribute("pageTitle", "Edit Author");
            model.addAttribute("formAction", "/authors/edit/" + id);
            return "author-form";
        } catch (EntityNotFoundException e) {
            // FIX: Catches specific typed exception, not all RuntimeExceptions
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        }
    }

    /**
     * POST /authors/edit/{id} — Handle update form submission.
     */
    @PostMapping("/edit/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Author");
            model.addAttribute("formAction", "/authors/edit/" + id);
            return "author-form";
        }
        try {
            authorService.updateAuthor(id, author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully!");
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Edit Author");
            model.addAttribute("formAction", "/authors/edit/" + id);
            return "author-form";
        } catch (EntityNotFoundException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Edit Author");
            model.addAttribute("formAction", "/authors/edit/" + id);
            return "author-form";
        }
    }

    /**
     * GET /authors/{id} — View single author details.
     */
    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable Long id, Model model,
                             RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(id);
            model.addAttribute("author", author);
            model.addAttribute("pageTitle", author.getName());
            return "author-detail";
        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        }
    }
}
