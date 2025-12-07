package com.lut.assignemnt4.repository;

import com.lut.assignemnt4.model.BookOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BookOrderRepository extends JpaRepository<BookOrder, UUID> {
}
