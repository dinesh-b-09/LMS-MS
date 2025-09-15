package com.book.controller;

import com.book.dto.BookFeignResponse;
import com.book.dto.BookRequest;
import com.book.dto.BookResponse;
import com.book.entity.Book;
import com.book.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController
{
    @Autowired
    private BookService bookService;

    @PostMapping("/addBook")
    public ResponseEntity<BookResponse> addBook(@RequestBody BookRequest bookRequest)
    {
        BookResponse response = bookService.addBook(bookRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getBooks/{email}")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(@PathVariable String email)
    {
        List<BookResponse> list = bookService.getBooksByAuthor(email);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    //transaction service api
    @GetMapping("/getBookNameAndAuthorName/{bookId}")
    public BookFeignResponse getBookNameAndAuthorName(@PathVariable int bookId)
    {
        return bookService.getBookNameAndAuthorName(bookId);
    }

}
