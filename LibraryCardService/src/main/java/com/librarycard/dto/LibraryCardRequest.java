package com.librarycard.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LibraryCardRequest
{
    String studentName;
    String studentEmail;
    int studentRegNo;

}
