package com.elie.attieh.library.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDate;

@Table("borrowing_records")
public class BorrowingRecord {
    @Id
    private Long id;
    private Long bookId;
    private Long patronId;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    public BorrowingRecord() {
    }

    public BorrowingRecord(Long bookId, Long patronId, LocalDate borrowDate, LocalDate returnDate) {
        this.bookId = bookId;
        this.patronId = patronId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public Long getPatronId() {
        return patronId;
    }

    public void setPatronId(Long patronId) {
        this.patronId = patronId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
