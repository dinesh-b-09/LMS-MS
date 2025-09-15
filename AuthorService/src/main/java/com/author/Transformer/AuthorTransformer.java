package com.author.Transformer;

import com.author.dto.AuthorRequest;
import com.author.dto.AuthorResponse;
import com.author.dto.BookResponse;
import com.author.entity.Author;

import java.util.List;

public class AuthorTransformer
{

    public static Author authorRequestToAuthor(AuthorRequest authorRequest)
    {
        return Author.builder()
                .age(authorRequest.getAge())
                .name(authorRequest.getName())
                .email(authorRequest.getEmail())
                .build();
    }

    public static AuthorResponse authorToAuthorResponse(Author author, List<BookResponse> list)
    {
        return AuthorResponse.builder()
                .age(author.getAge())
                .name(author.getName())
                .email(author.getEmail())
                .lastActivity(author.getLastActivity())
                .bookResponse(list)
                .build();
    }
}
