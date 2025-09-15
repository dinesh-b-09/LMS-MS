package com.author.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class AuthorResponse
{
    String name;

    int age;

    String email;

    Date lastActivity;

    List<BookResponse> bookResponse;

}
