package com.lut.assignemnt4.controller;

import com.lut.assignemnt4.dto.BookDTO;
import com.lut.assignemnt4.dto.BookExtraInfoDTO;
import com.lut.assignemnt4.dto.SuplierDTO;
import com.lut.assignemnt4.response.BookInfoResponse;
import com.lut.assignemnt4.response.BookResponse;
import com.lut.assignemnt4.response.SupplierResponse;
import com.lut.assignemnt4.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class BookController {

    @Autowired
    BookService bookService;

    @PostMapping("/insert-new-book")
    public void insertNewBook(@RequestBody BookDTO bookDTO){
        bookService.insertBook(bookDTO);
    }

    @PostMapping("/insert-new-supplier")
    public void insertNewSupplier(@RequestBody SuplierDTO suplierDTO){
        bookService.insertSupplier(suplierDTO);
    }

    @PutMapping("/delete-book")
    public void deleteBook(@RequestBody UUID bookId){
        bookService.deleteBook(bookId);
    }

    @GetMapping("/get-all-books")
    public List<BookInfoResponse> fetchAllBooks(){
        return bookService.fetchBooks();
    }

    @GetMapping("/get-all-suppliers")
    public List<SupplierResponse> fetchAllSuppliers(){
        return bookService.fetchSupplier();
    }

    @DeleteMapping("/delete-supplier/{supplier-id}")
    public void deleteSupplier(@PathVariable("supplier-id") String supplierId){
        bookService.deleteSupplier(supplierId);
    }

}
