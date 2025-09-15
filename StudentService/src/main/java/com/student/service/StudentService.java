package com.student.service;


import com.student.Enum.Gender;
import com.student.dto.StudentRequest;
import com.student.dto.StudentResponse;
import org.springframework.stereotype.Service;

import java.util.List;


public interface StudentService
{

    StudentResponse addStudent(StudentRequest studentRequest);

    StudentResponse getStudent(String email);

    List<StudentResponse> getAllStudents();

    List<StudentResponse> getStudentsByGender(Gender gender);

}
