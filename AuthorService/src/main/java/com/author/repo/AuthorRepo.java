package com.author.repo;

import com.author.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepo extends JpaRepository<Author,Integer>
{
    Author findByEmail(String email);

    boolean existsByEmail(String email);
}
