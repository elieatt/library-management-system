package com.elie.attieh.library.controllers;

import com.elie.attieh.library.dtos.book.BookCreateDTO;
import com.elie.attieh.library.dtos.book.BookUpdateDTO;
import com.elie.attieh.library.models.Book;
import com.elie.attieh.library.services.BookService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    /*********************** CREATE A NEW BOOK **********************/
    @PostMapping
    public Book createBook(@Valid @RequestBody BookCreateDTO bookCreateDTO) {

        return bookService.addBook(bookCreateDTO);

    }

    /*********************** UPDATE AN EXISTING BOOK **********************/
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable("id") Long id, @Valid @RequestBody BookUpdateDTO bookUpdateDTO) {
        return bookService.updateBook(id, bookUpdateDTO);
    }

    /*********************** GET ALL BOOKS **********************/
    @GetMapping
    public Iterable<Book> getAllBooks() {
        return bookService.getAllBooks();

    }

    /*********************** GET BOOK BY ID **********************/
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable("id") Long id) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isPresent()) {
            return book.get();
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book with id " + id + " not found");
    }

    /*********************** DELETE BOOK BY ID **********************/
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
