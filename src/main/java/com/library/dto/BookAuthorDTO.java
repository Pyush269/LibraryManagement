package com.library.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object (DTO) for the JPQL INNER JOIN query between Book and Author.
 * Using a typed DTO instead of Object[] provides compile-time safety and
 * eliminates positional index errors in the view layer.
 *
 * JPQL constructor expression used:
 *   SELECT new com.library.dto.BookAuthorDTO(b.title, b.genre, b.publishedYear,
 *          b.isbn, b.price, a.name, a.nationality)
 *   FROM Book b INNER JOIN b.author a
 */
public class BookAuthorDTO {

    private final String title;
    private final String genre;
    private final int publishedYear;
    private final String isbn;
    private final BigDecimal price;
    private final String authorName;
    private final String nationality;

    /** Required for JPQL constructor expression. */
    public BookAuthorDTO(String title, String genre, int publishedYear,
                         String isbn, BigDecimal price,
                         String authorName, String nationality) {
        this.title        = title;
        this.genre        = genre;
        this.publishedYear = publishedYear;
        this.isbn         = isbn;
        this.price        = price;
        this.authorName   = authorName;
        this.nationality  = nationality;
    }

    public String getTitle()        { return title; }
    public String getGenre()        { return genre; }
    public int getPublishedYear()   { return publishedYear; }
    public String getIsbn()         { return isbn; }
    public BigDecimal getPrice()    { return price; }
    public String getAuthorName()   { return authorName; }
    public String getNationality()  { return nationality; }
}
