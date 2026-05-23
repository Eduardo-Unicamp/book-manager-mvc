package com.saldanha.book_manager.repository;

import com.saldanha.book_manager.entity.Reading;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReadingRepository extends JpaRepository<Reading, UUID> {

}
