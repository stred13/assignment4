package com.lut.assignemnt4.service;

import com.lut.assignemnt4.dto.BookDTO;
import com.lut.assignemnt4.dto.BookExtraInfoDTO;
import com.lut.assignemnt4.dto.SuplierDTO;
import com.lut.assignemnt4.model.Book;
import com.lut.assignemnt4.repository.BookRepository;
import com.lut.assignemnt4.response.BookInfoResponse;
import com.lut.assignemnt4.response.BookResponse;
import com.lut.assignemnt4.response.SupplierResponse;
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
    RestClientConnect restClientConnect;

    public void insertBook(BookDTO bookDTO) {

        Book book = Book.builder()
                .author(bookDTO.getAuthor())
                .genre(bookDTO.getGenre())
                .title(bookDTO.getTitle())
                .price(bookDTO.getPrice())
                .build();

        Book savedBook = bookRepository.save(book);

        BookExtraInfoDTO bookExtraInfoDTO = BookExtraInfoDTO.builder()
                .bookId(savedBook.getBookId().toString())
                .tags(bookDTO.getTags())
                .supplierId(bookDTO.getSupplierId())
                .build();

        restClientConnect.addBookInfo(bookExtraInfoDTO);
    }

    public void insertSupplier(SuplierDTO supplierDTO) {
        restClientConnect.insertNewSupplier(supplierDTO);
    }

    public List<SupplierResponse> fetchSupplier() {
        return restClientConnect.fetchAllSuppliers();
    }

    public void deleteBook(UUID bookId) {
        restClientConnect.deleteBook(bookId.toString());
        bookRepository.deleteById(bookId);

    }

    public void deleteSupplier(String supplierId) {
        restClientConnect.deleteSupplier(supplierId);
    }

    public List<BookInfoResponse> fetchBooks(){
        List<BookResponse> bookResponse = restClientConnect.fetchAllBook();
        List<BookInfoResponse> bookInfoResponses = new ArrayList<>();
        bookRepository.findAll().forEach( book -> {
            String bookid = book.getBookId().toString();
            BookResponse bookMongo = bookResponse.stream().filter(
                    bookResponse1 ->  bookid.equals(bookResponse1.getBookId())
            ).findFirst().orElse(null);
            BookInfoResponse infoTemp = BookInfoResponse.builder()
                    .author(book.getAuthor())
                    .genre(book.getGenre())
                    .title(book.getTitle())
                    .price(book.getPrice())
                    .tags(bookMongo!=null ? bookMongo.getTags() : null)
                    .bookId(book.getBookId().toString())
                    .build();
            bookInfoResponses.add(infoTemp);
        });
        return bookInfoResponses;

    }
}
