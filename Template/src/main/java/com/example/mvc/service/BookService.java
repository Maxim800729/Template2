package com.example.mvc.service;

import com.example.mvc.model.Book;
import com.example.mvc.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) { this.repo = repo; }

    public List<Book> findAll() { return repo.findAll(); }

    public Book get(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
    }

    public Book create(Book b) { b.setId(null); return repo.save(b); }

    public Book update(Long id, Book patch) {
        Book b = get(id);
        b.setTitle(patch.getTitle());
        b.setAuthor(patch.getAuthor());
        b.setPrice(patch.getPrice());
        return repo.save(b);
    }

    public void delete(Long id) { repo.deleteById(id); }
}
