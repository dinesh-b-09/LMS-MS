package com.author.services;

import com.author.dto.AuthorRequest;
import com.author.dto.AuthorResponse;

import java.util.List;

public interface AuthorService
{
    AuthorResponse addAuthor(AuthorRequest authorRequest);

    List<AuthorResponse> getAuthorBooks(String email);

    AuthorResponse getAuthor(String email);
}
