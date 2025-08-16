package com.example.spring_ecommerce.service;

import com.example.spring_ecommerce.Entity.Book;
import com.example.spring_ecommerce.dto.BookRequest;
import com.example.spring_ecommerce.repository.BookRepository;
import com.example.spring_ecommerce.repository.ItemRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;


    public Book createBook(BookRequest request){
        Optional<Book> isExist= bookRepository.findByTitle(request.getTitle());
        if (isExist.isPresent()){
            throw new RuntimeException("Is alreary exists");
        }
        Book newBook=Book.builder()
                .title(request.getTitle())
                .genre(request.getGenre())
                .author(request.getAuthor())
                .availableCopies(request.getAvailableCopies()).build();
        return  bookRepository.save(newBook);

    }
    public Book updateById(String id,BookRequest request){
        Book isExists=bookRepository.findById(id).orElseThrow(()->new RuntimeException("Does not exists"));
        isExists.setAuthor(request.getAuthor());
        isExists.setTitle(request.getTitle());
        isExists.setGenre(request.getGenre());
        isExists.setAvailableCopies(request.getAvailableCopies());
        return bookRepository.save(isExists);
    }
    public void deleteById(String id){
        if(!bookRepository.existsById(id)){
            throw new RuntimeException("No id exists");
        }
        bookRepository.deleteById(id);
    }
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    public Book getBookById(String id){
        return bookRepository.findById(id).orElseThrow(()->new RuntimeException("Doesnt exists"));
    }

}
