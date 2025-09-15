package com.student.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.student.Enum.CardStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class LibraryCardResponse
{
    /* JSON response has a field like "cardNo" in library service but here in Student service
     has a field named card_number, Jackson won’t know they’re the same unless
      we tell it explicitly */
    @JsonProperty("cardNo")
    String card_number;

    Date issueDate;

    CardStatus cardStatus;

}
