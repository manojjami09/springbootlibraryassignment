package com.Manoj.Assignment1.service;

import com.Manoj.Assignment1.Entity.Book;
import com.Manoj.Assignment1.dto.BookRequest;
import com.Manoj.Assignment1.repo.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    //create
    public Book addBook(BookRequest request){
        Optional<Book> isExist = bookRepository.findByTitle(request.getTitle());
        if(isExist.isPresent()){
            throw new RuntimeException("Product Already Exists");
        }
        Book book =Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .genre(request.getGenre())
                .availableCopies(request.getAvailableCopies())
                .build();
        return bookRepository.save(book);
    }

    //get all
    public List<Book> getBooks(){
        return bookRepository.findAll();
    }

    //get by id
    public Book getBookById(Long bookId){
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with id:" + bookId));
    }

    //update
    public Book updateBookById(Long bookId, BookRequest request){
        Book isExistingBook = bookRepository.findById(bookId).orElseThrow(()->
                new RuntimeException(("Book not found with id" + bookId)));
        isExistingBook.setTitle(request.getTitle());
        isExistingBook.setAuthor(request.getAuthor());
        isExistingBook.setGenre(request.getGenre());
        isExistingBook.setAvailableCopies(request.getAvailableCopies());

        return bookRepository.save(isExistingBook);

    }

    //delete
    public void deleteBook(Long bookId){
        if(!bookRepository.existsById(bookId)){
            throw new RuntimeException("Book not found in library with id :" + bookId );
        }
        bookRepository.deleteById(bookId);
    }
}
