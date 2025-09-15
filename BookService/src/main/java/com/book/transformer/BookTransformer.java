package com.book.transformer;

import com.book.dto.BookRequest;
import com.book.dto.BookResponse;
import com.book.entity.Book;

public class BookTransformer {
    public static Book bookRequestToBook(BookRequest bookRequest)
    {
        return Book.builder()
                .title(bookRequest.getTitle())
                .noOfPages(bookRequest.getNoOfPages())
                .cost(bookRequest.getCost())
                .genre(bookRequest.getGenre())
                .authorName(bookRequest.getAuthorName())
                .authorEmail(bookRequest.getAuthorEmail())
                .build();
    }

    public static BookResponse bookToBookResponse(Book book)
    {
        return BookResponse.builder()
                .title(book.getTitle())
                .noOfPages(book.getNoOfPages())
                .cost(book.getCost())
                .genre(book.getGenre())
                .authorName(book.getAuthorName())
                .authorEmail(book.getAuthorEmail())
                .build();
    }


    public static BookResponse bookToBookResponseForAuthor(Book book)
    {
        return  BookResponse.builder()
                .title(book.getTitle())
                .noOfPages(book.getNoOfPages())
                .cost(book.getCost())
                .genre(book.getGenre())
                .build();
    }
}
