package com.book.repo;

import com.book.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepo extends JpaRepository<Book,Integer>
{

   List<Book> findByAuthorEmail(String email);

   boolean existsByAuthorEmail(String email);
}
