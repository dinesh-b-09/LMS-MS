package com.librarycard.repo;

import com.librarycard.entity.LibraryCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LibraryCardRepo extends JpaRepository<LibraryCard,Integer>
{
    Optional<LibraryCard> findByStudentEmail(String email);
}
