package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Digits;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Book entity — the "Many" side of the Many-to-One relationship with Author.
 *
 * FIXES APPLIED:
 *  1. price field changed from double → BigDecimal (monetary precision).
 *  2. equals() / hashCode() based on business key (isbn) — required by JPA spec.
 *  3. @Column(nullable=false) added to genre — DB-level constraint.
 *  4. @Max year corrected from 2024 → 2100.
 *  5. @NotNull + @DecimalMin added to price for proper validation.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false, length = 300)
    private String title;

    @NotBlank(message = "Genre is required")
    @Column(nullable = false, length = 100)  // FIX: DB-level NOT NULL constraint added
    private String genre;

    @Min(value = 1000, message = "Published year must be after 1000")
    @Max(value = 2100, message = "Published year must be a valid year")  // FIX: was hardcoded 2024
    private int publishedYear;

    @NotBlank(message = "ISBN is required")
    @Column(unique = true, nullable = false, length = 30)
    private String isbn;

    @Column(length = 1000)
    private String description;

    /**
     * FIX: Changed from primitive double to BigDecimal.
     * double suffers from floating-point precision errors (e.g. 0.1 + 0.2 != 0.3).
     * BigDecimal is the correct type for all monetary/financial values.
     */
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.00", message = "Price must be non-negative")
    @Digits(integer = 8, fraction = 2, message = "Price must have at most 2 decimal places")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Many Books → One Author
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    // ---- Constructors ----
    public Book() {}

    public Book(String title, String genre, int publishedYear, String isbn,
                String description, BigDecimal price, Author author) {
        this.title = title;
        this.genre = genre;
        this.publishedYear = publishedYear;
        this.isbn = isbn;
        this.description = description;
        this.price = price;
        this.author = author;
    }

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getPublishedYear() { return publishedYear; }
    public void setPublishedYear(int publishedYear) { this.publishedYear = publishedYear; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    /**
     * FIX: equals() based on business key (isbn) — required by JPA/Hibernate spec.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book other = (Book) o;
        return isbn != null && isbn.equals(other.isbn);
    }

    /**
     * FIX: Constant hashCode safe for transient (pre-persist) JPA entities.
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass());
    }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', isbn='" + isbn + "', publishedYear=" + publishedYear + "}";
    }
}
