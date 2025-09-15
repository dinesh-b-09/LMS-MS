package com.author.services;

import com.author.Transformer.AuthorTransformer;
import com.author.dto.AuthorRequest;
import com.author.dto.AuthorResponse;
import com.author.dto.BookResponse;
import com.author.entity.Author;
import com.author.exceptions.AuthorNotFoundException;
import com.author.externalservices.BookFeignService;
import com.author.repo.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService
{
    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private BookFeignService bookFeignService;

    @Override
    public AuthorResponse addAuthor(AuthorRequest authorRequest)
    {
        Author author = AuthorTransformer.authorRequestToAuthor(authorRequest);

        Author savedAuthor = authorRepo.save(author);

        List<BookResponse> list = bookFeignService.getBooksByAuthor(savedAuthor.getEmail());

        return AuthorTransformer.authorToAuthorResponse(savedAuthor, list);


    }


    @Override
    public AuthorResponse getAuthor(String email)
    {
        Author author = authorRepo.findByEmail(email);

        boolean authorExists = authorRepo.existsByEmail(email);

        if (!authorExists)
        {
            throw new AuthorNotFoundException("Invalid author email Id !!");
        }

        List<BookResponse> list = bookFeignService.getBooksByAuthor(author.getEmail());

        return AuthorTransformer.authorToAuthorResponse(author, list);

    }



    @Override
    public List<AuthorResponse> getAuthorBooks(String email)
    {

        return List.of();
    }


}
