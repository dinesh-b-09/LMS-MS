package com.student.external.services;

import com.student.dto.LibraryCardRequest;
import com.student.dto.LibraryCardResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "LibraryCardService")
public interface LibraryCardService
{

    @PostMapping("/libraryCard/addCard")
    LibraryCardResponse createLibraryCard(@RequestBody LibraryCardRequest libraryCardRequest);

    @GetMapping("/libraryCard/getCard/{email}")
    LibraryCardResponse getLibraryCard(@PathVariable String email);

}
