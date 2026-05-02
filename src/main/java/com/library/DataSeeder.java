package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * DataSeeder seeds the H2 in-memory database with 10 Authors and 10 Books on startup.
 *
 * FIX: All price values updated from primitive double to BigDecimal
 * to match the corrected Book.price field type.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataSeeder(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) {
            return; // Already seeded — idempotent guard
        }

        // ---- Seed 10 Authors ----
        Author a1 = authorRepository.save(new Author("George Orwell", "British", 1903,
                "george.orwell@library.com",
                "Eric Arthur Blair, known by his pen name George Orwell, was an English novelist and essayist."));
        Author a2 = authorRepository.save(new Author("J.K. Rowling", "British", 1965,
                "jk.rowling@library.com",
                "British author, philanthropist, and screenwriter best known for the Harry Potter series."));
        Author a3 = authorRepository.save(new Author("Haruki Murakami", "Japanese", 1949,
                "murakami@library.com",
                "Japanese writer known for deeply imaginative novels blending the mundane with the surreal."));
        Author a4 = authorRepository.save(new Author("Toni Morrison", "American", 1931,
                "toni.morrison@library.com",
                "Nobel Prize-winning American novelist. Known for Beloved and The Bluest Eye."));
        Author a5 = authorRepository.save(new Author("Gabriel García Márquez", "Colombian", 1927,
                "garcia.marquez@library.com",
                "Nobel laureate Colombian novelist famous for magical realism works."));
        Author a6 = authorRepository.save(new Author("Fyodor Dostoevsky", "Russian", 1821,
                "dostoevsky@library.com",
                "Russian novelist and short story writer whose works explore human psychology."));
        Author a7 = authorRepository.save(new Author("Jane Austen", "British", 1775,
                "jane.austen@library.com",
                "English novelist known for her six major novels interpreting the British landed gentry."));
        Author a8 = authorRepository.save(new Author("Leo Tolstoy", "Russian", 1828,
                "tolstoy@library.com",
                "Russian writer regarded as one of the greatest authors of all time."));
        Author a9 = authorRepository.save(new Author("Chinua Achebe", "Nigerian", 1930,
                "chinua.achebe@library.com",
                "Nigerian novelist. His debut Things Fall Apart is the most widely read book in modern African literature."));
        Author a10 = authorRepository.save(new Author("Franz Kafka", "Czech", 1883,
                "kafka@library.com",
                "German-speaking Bohemian novelist regarded as a major figure of 20th-century literature."));

        // ---- Seed 10 Books (FIX: prices use BigDecimal, not double) ----
        bookRepository.save(new Book("1984", "Dystopian Fiction", 1949,
                "ISBN-9780451524935",
                "A chilling portrayal of a totalitarian society under the omnipresent watch of Big Brother.",
                new BigDecimal("12.99"), a1));

        bookRepository.save(new Book("Animal Farm", "Political Satire", 1945,
                "ISBN-9780451526342",
                "A satirical allegorical novella reflecting events leading up to the Russian Revolution.",
                new BigDecimal("9.99"), a1));

        bookRepository.save(new Book("Harry Potter and the Philosopher's Stone", "Fantasy", 1997,
                "ISBN-9780747532699",
                "The first novel in the Harry Potter series follows a young wizard's first year at Hogwarts.",
                new BigDecimal("14.99"), a2));

        bookRepository.save(new Book("Norwegian Wood", "Literary Fiction", 1987,
                "ISBN-9780375704024",
                "A nostalgic story of loss and sexuality set in Tokyo during the late 1960s.",
                new BigDecimal("13.50"), a3));

        bookRepository.save(new Book("Kafka on the Shore", "Magical Realism", 2002,
                "ISBN-9781400079278",
                "A metaphysical page-turner about two characters whose paths seem bound to cross.",
                new BigDecimal("15.99"), a3));

        bookRepository.save(new Book("Beloved", "Historical Fiction", 1987,
                "ISBN-9781400033416",
                "A powerful story about the dehumanizing effects of slavery in post-Civil War America.",
                new BigDecimal("13.99"), a4));

        bookRepository.save(new Book("One Hundred Years of Solitude", "Magical Realism", 1967,
                "ISBN-9780060883287",
                "The multi-generational story of the Buendía family in the fictional town of Macondo.",
                new BigDecimal("16.99"), a5));

        bookRepository.save(new Book("Crime and Punishment", "Psychological Fiction", 1866,
                "ISBN-9780140449136",
                "Follows the mental anguish and moral dilemmas of Raskolnikov after he commits a murder.",
                new BigDecimal("11.99"), a6));

        bookRepository.save(new Book("Pride and Prejudice", "Romance", 1813,
                "ISBN-9780141439518",
                "A romantic novel following the emotional development of Elizabeth Bennet.",
                new BigDecimal("10.99"), a7));

        bookRepository.save(new Book("Things Fall Apart", "African Literature", 1958,
                "ISBN-9780385474542",
                "The story of Okonkwo, a proud Igbo warrior in pre-colonial Nigeria.",
                new BigDecimal("12.50"), a9));
    }
}
