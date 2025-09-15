package com.author.dto;

import com.author.Enum.Genre;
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
}
