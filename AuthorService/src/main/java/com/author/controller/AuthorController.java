package com.author.controller;

import com.author.dto.AuthorRequest;
import com.author.dto.AuthorResponse;
import com.author.services.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController
{

    @Autowired
    private AuthorService authorService;

    @PostMapping("/addAuthor")
    public ResponseEntity<AuthorResponse> addAuthor(@RequestBody AuthorRequest authorRequest)
    {
        AuthorResponse response = authorService.addAuthor(authorRequest);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getAuthor/{email}")
    public ResponseEntity<AuthorResponse> getAuthor(@PathVariable String email)
    {
        try
        {
            AuthorResponse response = authorService.getAuthor(email);
            return new ResponseEntity<>(response, HttpStatus.FOUND);
        }
        catch (Exception e)
        {
            String response = e.getMessage();
            return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
        }


    }



}
