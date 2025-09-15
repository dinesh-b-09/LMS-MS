package com.book.entity;

import com.book.Enum.Genre;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Book
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String title;

    int noOfPages;

    double cost;

    boolean issued;

    @Enumerated(EnumType.STRING)
    Genre genre;

    String authorName;

    @Column(nullable = false)
    String authorEmail;
}
