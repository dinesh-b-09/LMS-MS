package com.transaction.dto;

import com.transaction.Enum.TransactionStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IssueBookResponse
{
    String transactionNumber;

    Date transactionTime;

    TransactionStatus transactionStatus;

    BookResponse bookResponse;   // --> bookService has authorName and bookName

    //  libraryService has LibraryCardNumber and studentEmail
    LibraryCardResponse libraryCardResponse;
}
