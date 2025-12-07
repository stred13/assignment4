package com.lut.assignemnt4.service;


import com.lut.assignemnt4.dto.BookDTO;
import com.lut.assignemnt4.dto.BookExtraInfoDTO;
import com.lut.assignemnt4.dto.SuplierDTO;
import com.lut.assignemnt4.response.BookResponse;
import com.lut.assignemnt4.response.SupplierResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class RestClientConnect {


    RestClient defaultClient = RestClient.create();
    final String host= "http://localhost:8082";



    public List<BookDTO> getAllBookMongo(){

        return defaultClient.get()
                .uri(host.concat("/get-books"))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public Object addBookInfo(BookExtraInfoDTO bookDTO){
        return defaultClient.post()
                .uri(host.concat("/add-new-book"))
                .body(bookDTO)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public Object insertNewSupplier(SuplierDTO supplierDTO){
        return defaultClient.post()
                .uri(host.concat("/insert-new-supplier"))
                .body(supplierDTO)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public Object deleteSupplier(String id){
        return defaultClient.delete()
                .uri(host.concat("/delete-supplier/"+id))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public Object deleteBook(String bookId){
        return defaultClient.delete()
                .uri(host.concat("/delete-book/"+bookId))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public List<BookResponse> fetchAllBook(){
        return defaultClient.get()
                .uri(host.concat("/get-all-books"))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public List<SupplierResponse> fetchAllSuppliers(){
        return defaultClient.get()
                .uri(host.concat("/get-all-suppliers"))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }


}
