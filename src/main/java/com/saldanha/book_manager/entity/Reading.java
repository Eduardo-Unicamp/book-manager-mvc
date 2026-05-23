package com.saldanha.book_manager.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "readings")
public class Reading {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID reading_id;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;
    private int currentPage;
    private String readingStatus;//"read","reading" or "toRead"
    private LocalDate readingStartDate, readingFinishDate;


}
