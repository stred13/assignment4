package com.example.assignment4_1.controller;

import com.example.assignment4_1.dto.BookExtraInfoDTO;
import com.example.assignment4_1.dto.SupplierDTO;
import com.example.assignment4_1.model.Book;
import com.example.assignment4_1.model.Supplier;
import com.example.assignment4_1.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {

    @Autowired
    BookService bookService;

    @PostMapping("/add-new-book")
    public void insertBook(@RequestBody BookExtraInfoDTO bookExtraInfoDTO){
        bookService.insertBook(bookExtraInfoDTO);
    }

    @PostMapping("/insert-new-supplier")
    public void insertSupplier(@RequestBody SupplierDTO supplierDTO){
        bookService.insertSupplier(supplierDTO);
    }

    @DeleteMapping("/delete-book/{book-id}")
    public void deleteBook(@PathVariable("book-id") String bookId){
        bookService.deleteBook(bookId);
    }

    @DeleteMapping("/delete-supplier/{supplier-id}")
    public void deleteSupplier(@PathVariable("supplier-id") String supplierId){
        bookService.deleteSupplier(supplierId);
    }

    @GetMapping("/get-all-books")
    public List<Book> getAllBooks(){
        return bookService.fetchBookData();
    }

    @GetMapping("/get-all-suppliers")
    public List<Supplier> getAllSuppliers(){
        return bookService.fetchSupplierData();
    }

}
