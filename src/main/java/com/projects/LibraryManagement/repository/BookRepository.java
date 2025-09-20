package com.projects.LibraryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projects.LibraryManagement.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
