package com.library.controller;

import com.library.exception.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Global exception handler for all Spring MVC controllers.
 *
 * FIX: Replaces the Tomcat white-label error page with a user-friendly error.jsp view.
 * Without this, any unhandled exception exposes a raw stack trace to users.
 *
 * Handles:
 *  - EntityNotFoundException  → friendly "not found" message
 *  - DataIntegrityViolationException → DB constraint message
 *  - General Exception        → generic fallback message
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handle entity-not-found errors (typed, specific).
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public String handleEntityNotFound(EntityNotFoundException ex, Model model) {
        model.addAttribute("errorTitle", "Not Found");
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("errorDetail",
                "The " + ex.getEntityType() + " you are looking for does not exist.");
        return "error";
    }

    /**
     * Handle database constraint violations (e.g. duplicate email, duplicate ISBN).
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrity(DataIntegrityViolationException ex, Model model) {
        model.addAttribute("errorTitle", "Data Conflict");
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("errorDetail",
                "A data integrity constraint was violated. Please check your input.");
        return "error";
    }

    /**
     * Catch-all for any other unexpected exception.
     * Prevents Tomcat white-label error page from appearing.
     */
    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, Model model) {
        model.addAttribute("errorTitle", "Unexpected Error");
        model.addAttribute("errorMessage", "An unexpected error occurred.");
        model.addAttribute("errorDetail", ex.getMessage());
        return "error";
    }
}
