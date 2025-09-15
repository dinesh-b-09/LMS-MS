package com.book.services;

import com.book.dto.BookFeignResponse;
import com.book.dto.BookRequest;
import com.book.dto.BookResponse;

import java.util.List;

public interface BookService
{
    BookResponse addBook(BookRequest bookRequest);

    List<BookResponse> getBooksByAuthor(String email);

    BookFeignResponse getBookNameAndAuthorName(int bookId);
}
