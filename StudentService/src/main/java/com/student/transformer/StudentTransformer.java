package com.student.transformer;

import com.student.dto.LibraryCardResponse;
import com.student.dto.StudentRequest;
import com.student.dto.StudentResponse;
import com.student.entity.Student;

public class StudentTransformer
{

    public static Student studentRequestToStudent(StudentRequest studentRequest)
    {
        return Student.builder()
                .age(studentRequest.getAge())
                .name(studentRequest.getName())
                .email(studentRequest.getEmail())
                .gender(studentRequest.getGender())
                .build();
    }

    public static StudentResponse studentToStudentResponse(Student savedStudent, LibraryCardResponse libraryCardResponse)
    {
        return StudentResponse.builder()
                .age(savedStudent.getAge())
                .name(savedStudent.getName())
                .email(savedStudent.getEmail())
                .gender(savedStudent.getGender())
                .libraryCardResponse(libraryCardResponse)
                .build();
    }
}
