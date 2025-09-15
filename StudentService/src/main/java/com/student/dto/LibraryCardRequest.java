package com.student.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class LibraryCardRequest
{
    @JsonProperty("studentName")
    String name;

    @JsonProperty("studentEmail")
    String email;

    @JsonProperty("studentRegNo")
    int regNo;
}
