package com.transaction.transformer;

import com.transaction.Enum.TransactionStatus;
import com.transaction.dto.BookResponse;
import com.transaction.dto.LibraryCardResponse;
import com.transaction.entity.Transaction;

import java.util.UUID;

public class TransactionTransformer
{
    public static Transaction prepareTransaction(BookResponse bookResponse, LibraryCardResponse cardResponse) {
        return Transaction.builder()
                .transactionNumber(String.valueOf(UUID.randomUUID()))
                .transactionStatus(TransactionStatus.SUCCESS)
                .bookName(bookResponse.getBookName())
                .studentEmail(cardResponse.getStudentEmail())
                .cardNumber(cardResponse.getLibraryCardNumber())
                .build();
    }
}
