package com.example.spring_ecommerce.controller;

import com.example.spring_ecommerce.Entity.Book;
import com.example.spring_ecommerce.dto.BookRequest;
import com.example.spring_ecommerce.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    BookService bookService;

    @GetMapping
    public ResponseEntity<List<Book>> getAll(){
        return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<Book> getById(@PathVariable String bookId){
        return new ResponseEntity<>(bookService.getBookById(bookId),HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody BookRequest request){
        return new ResponseEntity<>(bookService.createBook(request),HttpStatus.CREATED);
    }
    @PutMapping("/{bookId}")
    public ResponseEntity<Book> updateBook(@PathVariable String bookId,@RequestBody BookRequest request){
        return new ResponseEntity<>(bookService.updateById(bookId,request),HttpStatus.CREATED);
    }
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable String bookId){
        bookService.deleteById(bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
