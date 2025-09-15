package com.librarycard.controller;

import com.librarycard.dto.CardFeignResponse;
import com.librarycard.dto.LibraryCardRequest;
import com.librarycard.dto.LibraryCardResponse;
import com.librarycard.services.LibraryCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("libraryCard")
public class LibraryCardController
{

    @Autowired
    private LibraryCardService libraryCardService;

    @PostMapping("/addCard")
    public LibraryCardResponse createLibraryCard(@RequestBody LibraryCardRequest libraryCardRequest)
    {
        return libraryCardService.createLibraryCard(libraryCardRequest);
    }

    @GetMapping("/getCard/{email}")
    public LibraryCardResponse getLibraryCardByEmail(@PathVariable String email)
    {
        return libraryCardService.getLibraryCardByEmail(email);
    }


    //transaction service api
    @GetMapping("/getStudentEmailAndCardNo/{email}")
    public CardFeignResponse getStudentEmailAndCardNo(@PathVariable String email)
    {
        return libraryCardService.getStudentEmailAndCardNo(email);
    }



}
