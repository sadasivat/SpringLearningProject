package com.example.SpringLearningProject.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.Collection;
import java.util.Collections;

@RestController
@RequestMapping("/api/book")
public class BookController {

    //@Autowired
    //private BookRepository repository;

    @GetMapping("/{id}")
    public Book findById(@PathVariable long id) {
        return new Book();
    }

    @GetMapping("/")
    public Collection<Book> findBooks() {
        return Collections.EMPTY_LIST;
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Book updateBook(
            @PathVariable("id") final String id, @RequestBody final Book book) {
        return book;
    }
}
