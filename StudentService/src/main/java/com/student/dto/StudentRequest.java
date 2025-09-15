package com.student.dto;

import com.student.Enum.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class StudentRequest
{
    String name;

    int age;

    String email;

    Gender gender;
}
