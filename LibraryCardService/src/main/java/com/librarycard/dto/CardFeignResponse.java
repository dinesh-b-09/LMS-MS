package com.librarycard.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CardFeignResponse
{
    String libraryCardNumber;

    String studentEmail;
}
