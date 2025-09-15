package com.student.dto;

import com.student.Enum.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentResponse
{
    String name;

    String email;

    int age;

    Gender gender;

    // String message;

    //  String cardIssuedNo; - we are giving library card response dto attributes
    LibraryCardResponse libraryCardResponse;
}
