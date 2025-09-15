package com.librarycard.services;

import com.librarycard.dto.CardFeignResponse;
import com.librarycard.dto.LibraryCardRequest;
import com.librarycard.dto.LibraryCardResponse;

public interface LibraryCardService
{

    LibraryCardResponse createLibraryCard(LibraryCardRequest libraryCardRequest) ;

    LibraryCardResponse getLibraryCardByEmail(String email);

    CardFeignResponse getStudentEmailAndCardNo(String email);
}
