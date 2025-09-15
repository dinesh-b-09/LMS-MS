package com.transaction.dto;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LibraryCardResponse
{
    String libraryCardNumber;

    String studentEmail;

}
