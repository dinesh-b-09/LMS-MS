package com.student.repo;

import com.student.Enum.Gender;
import com.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>
{
   // Student findByEmail(String email);
   Optional<Student> findByEmail(String email);

   List<Student> findByGender(Gender gender);
}
