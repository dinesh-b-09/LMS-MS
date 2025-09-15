package com.book.dto;

import com.book.Enum.Genre;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookResponse
{
    String title;

    int noOfPages;

    double cost;

    Genre genre;

    String authorName;

    String authorEmail;
}
