package com.librarycard.services;

import com.librarycard.dto.CardFeignResponse;
import com.librarycard.dto.LibraryCardRequest;
import com.librarycard.dto.LibraryCardResponse;
import com.librarycard.entity.LibraryCard;
import com.librarycard.exception.CardNotFoundException;
import com.librarycard.repo.LibraryCardRepo;
import com.librarycard.transformer.LibraryCardTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LibraryCardServiceImpl implements LibraryCardService
{
    @Autowired
    private LibraryCardRepo libraryCardRepo;

    @Override
    public LibraryCardResponse createLibraryCard(LibraryCardRequest libraryCardRequest)
    {
        LibraryCard libraryCard = LibraryCardTransformer.prepareLibraryCard(libraryCardRequest);

        // save in database
        LibraryCard savedCard = libraryCardRepo.save(libraryCard);

        return LibraryCardTransformer.libraryCardToLibraryCardResponse(savedCard);
    }

    @Override
    public LibraryCardResponse getLibraryCardByEmail(String email)
    {
        Optional<LibraryCard> optionalLibraryCard = libraryCardRepo.findByStudentEmail(email);

        LibraryCard libraryCard = optionalLibraryCard.get();

        return LibraryCardTransformer.libraryCardToLibraryCardResponse(libraryCard);
    }

    @Override
    public CardFeignResponse getStudentEmailAndCardNo(String email)
    {
        Optional<LibraryCard> optionalLibraryCard = libraryCardRepo.findByStudentEmail(email);

        if(optionalLibraryCard.isEmpty())
        {
            throw new CardNotFoundException("Invalid Email ID !!!! ");
        }

        LibraryCard libraryCard = optionalLibraryCard.get();

        CardFeignResponse response = new CardFeignResponse();
        response.setStudentEmail(libraryCard.getStudentEmail());
        response.setLibraryCardNumber(libraryCard.getCardNumber());

        return response;
    }
}
