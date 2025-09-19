package com.driving.basicSecurity.BookMangment.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.driving.basicSecurity.BookMangment.entity.Book;
import com.driving.basicSecurity.BookMangment.service.BookSerive;

@RestController
@RequestMapping("/book")
public class BookController {

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    @Autowired
    private BookSerive bookservice;

    @PostMapping("/save")
    public ResponseEntity<Book> addBook(@RequestBody Book b) {
        logger.info("Request to add new book: {}", b);

        Book addNewBook = bookservice.addNewBook(b);
        logger.info("Book added successfully with ID: {}", addNewBook.getId());

        return new ResponseEntity<>(addNewBook, HttpStatus.CREATED);
    }

    @GetMapping("/getbook")
    public ResponseEntity<List<Book>> getAllBooks() {
        logger.info("Request to fetch all books");

        List<Book> allBook = bookservice.getAllBook();
        logger.info("Fetched {} books", allBook.size());

        return new ResponseEntity<>(allBook, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Book> updatBooks(@PathVariable Long id, @RequestBody Book b) {
        logger.info("Request to update book with ID: {}", id);

        Book updatedBook = bookservice.updatedBook(id, b);
        if (updatedBook != null) {
            logger.info("Book with ID {} updated successfully", id);
            return new ResponseEntity<>(updatedBook, HttpStatus.OK);
        } else {
            logger.warn("Book with ID {} not found for update", id);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> bookdelete(@PathVariable Long id) {
        logger.info("Request to delete book with ID: {}", id);

        String deleteBook = bookservice.deleteBook(id);
        if (deleteBook != null) {
            logger.info("Book with ID {} deleted successfully", id);
            return new ResponseEntity<>(deleteBook, HttpStatus.OK);
        } else {
            logger.warn("Book with ID {} not found for deletion", id);
            return new ResponseEntity<>("Book not found", HttpStatus.NOT_FOUND);
        }
    }
}