package com.example.mvc.controller;

import com.example.mvc.model.Book;
import com.example.mvc.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService books;
    public BookController(BookService books) { this.books = books; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", books.findAll());
        return "books/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("book") Book book, BindingResult br) {
        if (br.hasErrors()) return "books/form";
        books.create(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", books.get(id));
        return "books/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("book") Book book, BindingResult br) {
        if (br.hasErrors()) return "books/form";
        books.update(id, book);
        return "redirect:/books";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        books.delete(id);
        return "redirect:/books";
    }
}
