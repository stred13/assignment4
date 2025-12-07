package com.example.assignment4_1.service;

import com.example.assignment4_1.dto.BookExtraInfoDTO;
import com.example.assignment4_1.dto.SupplierDTO;
import com.example.assignment4_1.model.Book;
import com.example.assignment4_1.model.Supplier;
import com.example.assignment4_1.repository.BookRepository;
import com.example.assignment4_1.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    @Autowired
    SupplierRepository supplierRepository;

    public void insertBook(BookExtraInfoDTO bookInfo){
        Book book = Book.builder()
                .bookId(bookInfo.getBookId())
                .tags(bookInfo.getTags())
                .build();

        Supplier supplier = supplierRepository.findById(bookInfo.getSupplierId()).orElse(null);

        if(supplier.getBookIds() == null){
            supplier.setBookIds(new ArrayList<>());
        }

        supplier.getBookIds().add(bookInfo.getBookId());

        supplierRepository.save(supplier);
        bookRepository.save(book);
    }

    public void insertSupplier(SupplierDTO supplierInfo){
        Supplier supplier = Supplier.builder()
                .bookIds(supplierInfo.getBookIds())
                .contactEmail(supplierInfo.getContactEmail())
                .name(supplierInfo.getName())
                .phone(supplierInfo.getPhone())
                .build();

        supplierRepository.save(supplier);
    }

    public void deleteSupplier(String supplierId){
        supplierRepository.deleteById(supplierId);
    }

    public void deleteBook(String bookId){
        bookRepository.deleteBookByBookId(bookId);
    }

    public List<Book> fetchBookData(){
        return bookRepository.findAll();
    }

    public List<Supplier> fetchSupplierData(){
        return (List<Supplier>) supplierRepository.findAll();
    }
}
