// src/main/java/com/example/crudapp/BookController.java
package com.example.crudapp;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private final Map<Long, Book> books = new HashMap<>();
    private long nextId = 1;
    private final Environment env;

    public BookController(Environment env) {
        this.env = env;
    }

    private boolean isProd() {
        return Arrays.asList(env.getActiveProfiles()).contains("prod");
    }

    @PostMapping
    public Object create(@RequestBody Book book) {
        if (!isProd()) return "Доступ заборонено в dev-режимі";
        book.setId(nextId++);
        books.put(book.getId(), book);
        return book;
    }

    @GetMapping
    public List<Book> getAll() {
        return new ArrayList<>(books.values());
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return books.get(id);
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable Long id, @RequestBody Book updatedBook) {
        if (!isProd()) return "Доступ заборонено в dev-режимі";
        if (books.containsKey(id)) {
            updatedBook.setId(id);
            books.put(id, updatedBook);
            return updatedBook;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public Object delete(@PathVariable Long id) {
        if (!isProd()) return "Доступ заборонено в dev-режимі";
        books.remove(id);
        return "Видалено";
    }
}