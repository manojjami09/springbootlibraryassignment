package com.Manoj.Assignment1.controller;

import com.Manoj.Assignment1.Entity.Book;
import com.Manoj.Assignment1.dto.BookRequest;
import com.Manoj.Assignment1.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody BookRequest request){
        return new ResponseEntity<>(bookService.addBook(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getBooks(){
        return new ResponseEntity<>(bookService.getBooks(), HttpStatus.OK);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<Book> getBookById(@PathVariable Long bookId){
        return new ResponseEntity<>(bookService.getBookById(bookId), HttpStatus.OK);
    }


    @PutMapping("/{bookId}")
    public ResponseEntity<Book> updateBookById(@PathVariable Long bookId, @RequestBody BookRequest request){
        Book updated = bookService.updateBookById(bookId, request);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{book_id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId){
        bookService.deleteBook(bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
