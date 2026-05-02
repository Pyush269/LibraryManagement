package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Author entity — the "One" side of the One-to-Many relationship with Book.
 *
 * FIX APPLIED:
 *  1. equals() / hashCode() based on business key (email) — required by JPA spec.
 *  2. @Column(nullable=false) added to nationality — DB-level constraint, not just UI.
 *  3. @Max year updated from 2024 → 2100 (no longer historically incorrect).
 */
@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false, length = 150)
    private String name;

    @NotBlank(message = "Nationality is required")
    @Column(nullable = false, length = 80)  // FIX: DB-level NOT NULL constraint added
    private String nationality;

    @Min(value = 1000, message = "Birth year must be after 1000")
    @Max(value = 2100, message = "Birth year must be a valid year")  // FIX: was hardcoded 2024
    private int birthYear;

    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    @Column(unique = true, nullable = false, length = 200)
    private String email;

    @Column(length = 500)
    private String biography;

    // One Author → Many Books
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Book> books = new ArrayList<>();

    // ---- Constructors ----
    public Author() {}

    public Author(String name, String nationality, int birthYear, String email, String biography) {
        this.name = name;
        this.nationality = nationality;
        this.birthYear = birthYear;
        this.email = email;
        this.biography = biography;
    }

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public int getBirthYear() { return birthYear; }
    public void setBirthYear(int birthYear) { this.birthYear = birthYear; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBiography() { return biography; }
    public void setBiography(String biography) { this.biography = biography; }

    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    /**
     * FIX: equals() based on business key (email) — required by JPA/Hibernate spec.
     * Avoids silent failures in Set-based collections and dirty-checking.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Author)) return false;
        Author other = (Author) o;
        // Use business key (email) rather than DB-generated id
        return email != null && email.equalsIgnoreCase(other.email);
    }

    /**
     * FIX: hashCode() must be consistent with equals().
     * Using class hashCode (constant) is the safe JPA pattern when id may be null
     * before persist (transient state).
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass());
    }

    @Override
    public String toString() {
        return "Author{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
