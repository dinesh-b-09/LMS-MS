package com.librarycard.dto;

import com.librarycard.Enum.CardStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LibraryCardResponse
{
    String cardNo;
    CardStatus cardStatus;
    Date issueDate;
}
