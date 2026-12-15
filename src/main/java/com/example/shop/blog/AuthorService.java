package com.example.shop.blog;

import java.util.List;
import java.util.function.Supplier;

import jakarta.persistence.EntityManagerFactory;

import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthorService {

    private final AuthorRepository repo;
    private final Statistics statistics;

    public AuthorService(AuthorRepository repo, EntityManagerFactory emf) {
        this.repo = repo;
        this.statistics = emf.unwrap(SessionFactory.class).getStatistics();
    }

    /** N+1: 1 query for authors + 1 query per author for books. */
    public LoadResult slow() {
        return measure("findAll() + lazy books (N+1)", () -> repo.findAll());
    }

    /** One query with a join. */
    public LoadResult fast() {
        return measure("@EntityGraph (one join query)", () -> repo.findAllWithBooks());
    }

    public List<AuthorView> sample(int limit) {
        return repo.findAllWithBooks().stream().limit(limit).map(AuthorView::from).toList();
    }

    private LoadResult measure(String strategy, Supplier<List<Author>> loader) {
        statistics.clear();
        long start = System.nanoTime();

        List<Author> authors = loader.get();
        int books = 0;
        for (Author a : authors) {
            books += a.getBooks().size(); // touching the books triggers the lazy queries
        }

        long ms = (System.nanoTime() - start) / 1_000_000;
        return new LoadResult(strategy, authors.size(), books, statistics.getPrepareStatementCount(), ms);
    }

    public record LoadResult(String strategy, int authors, int books, long sqlStatements, long timeMs) {}

    public record AuthorView(String name, List<String> books) {
        static AuthorView from(Author a) {
            return new AuthorView(a.getName(), a.getBooks().stream().map(Book::getTitle).toList());
        }
    }
}
