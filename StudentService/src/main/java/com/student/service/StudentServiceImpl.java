package com.student.service;

import com.student.Enum.Gender;
import com.student.dto.LibraryCardRequest;
import com.student.dto.LibraryCardResponse;
import com.student.dto.StudentRequest;
import com.student.dto.StudentResponse;
import com.student.entity.Student;
import com.student.exception.StudentNotFoundException;
import com.student.external.services.LibraryCardService;
import com.student.repo.StudentRepo;
import com.student.transformer.StudentTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService
{

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private LibraryCardService libraryCardService;


    @Override
    public StudentResponse addStudent(StudentRequest studentRequest)
    {
        Student student = StudentTransformer.studentRequestToStudent(studentRequest);

        Student savedStudent = studentRepo.save(student);

//        LibraryCardRequest libraryCardRequest = new LibraryCardRequest();
//        libraryCardRequest.setName(savedStudent.getName());
//        libraryCardRequest.setEmail(savedStudent.getEmail());

        LibraryCardRequest libraryCardRequest = LibraryCardRequest.builder()
                .email(savedStudent.getEmail())
                .name(savedStudent.getName())
                .regNo(savedStudent.getRegNo())
                .build();


        LibraryCardResponse libraryCardResponse = libraryCardService.createLibraryCard(libraryCardRequest);


        return StudentTransformer.studentToStudentResponse(savedStudent,libraryCardResponse);


    }

    @Override
    public StudentResponse getStudent(String email)
    {
        Optional<Student> optionalStudent = studentRepo.findByEmail(email);

        if(optionalStudent.isEmpty())
        {
            throw new StudentNotFoundException("Invalid Student email!!");
        }

        Student student = optionalStudent.get();

        LibraryCardResponse libraryCardResponse = libraryCardService.getLibraryCard(email);

        return StudentTransformer.studentToStudentResponse(student,libraryCardResponse);
    }

    @Override
    public List<StudentResponse> getAllStudents()
    {
        List<Student> allStudents = studentRepo.findAll();
        List<StudentResponse> studentResponses = new ArrayList();

        for(Student student:allStudents)
        {
            LibraryCardResponse libraryCardResponse = libraryCardService.getLibraryCard(student.getEmail());
            studentResponses.add(StudentTransformer.studentToStudentResponse(student,libraryCardResponse));
        }
        return studentResponses;
    }

    @Override
    public List<StudentResponse> getStudentsByGender(Gender gender)
    {
        List<Student> studentsByGender = studentRepo.findByGender(gender);
        List<StudentResponse> studentResponses = new ArrayList();

        for(Student student:studentsByGender)
        {
            LibraryCardResponse libraryCardResponse = libraryCardService.getLibraryCard(student.getEmail());
            studentResponses.add(StudentTransformer.studentToStudentResponse(student,libraryCardResponse));
        }
        return studentResponses;
    }


}
