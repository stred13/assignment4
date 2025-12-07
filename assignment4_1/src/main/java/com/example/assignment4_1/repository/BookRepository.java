package com.example.assignment4_1.repository;

import com.example.assignment4_1.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends MongoRepository<Book,String> {

    void deleteBookByBookId(String bookId);
}
