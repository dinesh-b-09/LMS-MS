package com.book.services;

import com.book.dto.BookFeignResponse;
import com.book.dto.BookRequest;
import com.book.dto.BookResponse;
import com.book.entity.Book;
import com.book.exceptions.AuthorNotFoundException;
import com.book.exceptions.BookNotFoundException;
import com.book.repo.BookRepo;
import com.book.transformer.BookTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService
{

    @Autowired
    private BookRepo bookRepo;

    @Override
    public BookResponse addBook(BookRequest bookRequest)
    {
        Book book = BookTransformer.bookRequestToBook(bookRequest);

        bookRepo.save(book);

        return BookTransformer.bookToBookResponse(book);

    }

    @Override
    public List<BookResponse> getBooksByAuthor(String email)
    {

        List<Book> books = bookRepo.findByAuthorEmail(email);
        List<BookResponse> list = new ArrayList<>();

        // If author doesn't exist or has no books, return empty list
        if (books.isEmpty())
        {
            return Collections.emptyList();
        }

        for (Book book : books)
        {
            list.add(BookTransformer.bookToBookResponseForAuthor(book));
        }

        return list;

    }

    @Override
    public BookFeignResponse getBookNameAndAuthorName(int bookId)
    {
        Optional<Book> optionalBook = bookRepo.findById(bookId);



        if(optionalBook.isEmpty())
        {
            throw new BookNotFoundException("Invalid book ID !!!! ");
        }

        Book book = optionalBook.get();

        book.setIssued(true);
        bookRepo.save(book);

        BookFeignResponse response = new BookFeignResponse();
        response.setAuthorName(book.getAuthorName());
        response.setBookName(book.getTitle());

        return response;
    }
}
