package com.example.persistency.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.persistency.model.Book;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Long>{ }
