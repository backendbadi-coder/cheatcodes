package com.example.shop.blog;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Creates 1000 authors with 3 books each (configurable), so N+1 becomes visible. */
@Component
public class AuthorSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AuthorSeeder.class);

    private static final String[] FIRST_NAMES = {
            "Ravi", "Sita", "Arjun", "Lakshmi", "Kiran", "Anjali", "Suresh", "Divya", "Mahesh", "Priya",
            "Venkat", "Swathi", "Rahul", "Keerthi", "Srinivas", "Bhavana", "Naveen", "Harika", "Ramesh", "Sravani",
            "Vijay", "Pooja", "Ajay", "Madhavi", "Teja"};

    private static final String[] LAST_NAMES = {
            "Reddy", "Rao", "Sharma", "Naidu", "Varma", "Chowdary", "Kumar", "Prasad", "Murthy", "Gupta",
            "Iyer", "Shetty", "Patel", "Nair", "Menon", "Pillai", "Das", "Joshi", "Mehta", "Kapoor",
            "Sastry", "Goud", "Raju", "Babu", "Achari", "Yadav", "Kulkarni", "Desai", "Bhat", "Hegde",
            "Agarwal", "Mishra", "Pandey", "Tiwari", "Saxena", "Bose", "Sen", "Ghosh", "Dutta", "Roy"};

    private static final String[] TOPICS = {
            "Java Basics", "Spring Boot in Action", "SQL Made Simple", "Clean Code Stories", "Microservices Guide",
            "Docker for Beginners", "Kubernetes Handbook", "Design Patterns", "REST API Design", "Testing with JUnit",
            "Hibernate Deep Dive", "Cloud Native Java", "Algorithms in Telugu", "System Design Notes", "DevOps Daily"};

    private final AuthorRepository repo;
    private final int authorCount;
    private final int booksPerAuthor;

    public AuthorSeeder(AuthorRepository repo,
                        @Value("${demo.authors:1000}") int authorCount,
                        @Value("${demo.books-per-author:3}") int booksPerAuthor) {
        this.repo = repo;
        this.authorCount = authorCount;
        this.booksPerAuthor = booksPerAuthor;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) {
            return;
        }
        long start = System.currentTimeMillis();
        int combos = FIRST_NAMES.length * LAST_NAMES.length; // 25 x 40 = 1000 unique names
        List<Author> authors = new ArrayList<>(authorCount);
        for (int i = 0; i < authorCount; i++) {
            String name = FIRST_NAMES[i % FIRST_NAMES.length] + " " + LAST_NAMES[(i / FIRST_NAMES.length) % LAST_NAMES.length];
            if (i >= combos) {
                name += " " + (i / combos + 1); // keep names unique above 1000
            }
            Author author = new Author(name);
            for (int j = 0; j < booksPerAuthor; j++) {
                author.addBook(new Book(TOPICS[(i + j) % TOPICS.length] + " - Vol. " + (j + 1)));
            }
            authors.add(author);
        }
        repo.saveAll(authors);
        log.info("Seeded {} authors and {} books in {} ms",
                authorCount, authorCount * booksPerAuthor, System.currentTimeMillis() - start);
    }
}
