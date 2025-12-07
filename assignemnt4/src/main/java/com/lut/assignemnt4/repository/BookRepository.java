package com.lut.assignemnt4.repository;

import com.lut.assignemnt4.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {

    void deleteById(UUID id);

}
