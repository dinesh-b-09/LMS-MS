package com.student.controller;

import com.student.Enum.Gender;
import com.student.dto.StudentRequest;
import com.student.dto.StudentResponse;
import com.student.entity.Student;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController
{

    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public ResponseEntity<StudentResponse> addStudent(@RequestBody StudentRequest studentRequest)
    {
        StudentResponse response = studentService.addStudent(studentRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @GetMapping("/getStudent/{email}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable String email)
    {
        try
        {
            StudentResponse studentResponse = studentService.getStudent(email);
            return new ResponseEntity<>(studentResponse, HttpStatus.FOUND);
        }
        catch (Exception e)
        {
            return  new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/allStudents")
    public ResponseEntity<List<StudentResponse>> getAllStudents()
    {
        List<StudentResponse> allStudents = studentService.getAllStudents();
        return new ResponseEntity<>(allStudents, HttpStatus.OK);
    }

    @GetMapping("/getStudentsByGender/{gender}")
    public ResponseEntity<List<StudentResponse>> getStudentsByGender(@PathVariable Gender gender)
    {
        List<StudentResponse> studentsByGender = studentService.getStudentsByGender(gender);
        return new ResponseEntity<>(studentsByGender, HttpStatus.FOUND);
    }


}
