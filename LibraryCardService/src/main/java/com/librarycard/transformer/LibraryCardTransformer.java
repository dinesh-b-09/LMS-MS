package com.librarycard.transformer;

import com.librarycard.Enum.CardStatus;
import com.librarycard.dto.LibraryCardRequest;
import com.librarycard.dto.LibraryCardResponse;
import com.librarycard.entity.LibraryCard;

import java.util.UUID;

public class LibraryCardTransformer {
    public static LibraryCard prepareLibraryCard(LibraryCardRequest libraryCardRequest)
    {
        return LibraryCard.builder()
                .cardNumber(String.valueOf(UUID.randomUUID()))
                .cardStatus(CardStatus.ACTIVE)
                .studentName(libraryCardRequest.getStudentName())
                .studentEmail(libraryCardRequest.getStudentEmail())
                .studentRegNo(libraryCardRequest.getStudentRegNo())
                .build();
    }

    public static LibraryCardResponse libraryCardToLibraryCardResponse(LibraryCard savedCard)
    {
        return LibraryCardResponse.builder()
                .cardNo(savedCard.getCardNumber())
                .cardStatus(savedCard.getCardStatus())
                .issueDate(savedCard.getIssueDate())
                .build();
    }
}
