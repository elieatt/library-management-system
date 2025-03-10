package com.elie.attieh.library.services;

import com.elie.attieh.library.models.BorrowingRecord;
import com.elie.attieh.library.repositories.BorrowingRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class BorrowingRecordService {
  @Autowired
  private BorrowingRecordRepository borrowingRecordRepository;
  @Autowired
  private BookService bookService;
  @Autowired
  private PatronService patronService;

  public Iterable<BorrowingRecord> getAllBorrowingRecords() {
    return borrowingRecordRepository.findAll();
  }

  public Optional<BorrowingRecord> getBorrowingRecordById(Long id) {
    return borrowingRecordRepository.findById(id);
  }

  public BorrowingRecord borrowBook(Long bookId, Long patronId) {

    bookService.getBookById(bookId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book with id " + bookId + " not found"));

    patronService.getPatronById(patronId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
        "Patron with id " + patronId + " not found"));

    if (borrowingRecordRepository.existsByBookIdAndReturnDateIsNull(bookId)) {
      throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Book is already borrowed");
    }

    BorrowingRecord record = new BorrowingRecord(bookId, patronId, LocalDate.now(), null);
    return borrowingRecordRepository.save(record);
  }

  public BorrowingRecord returnBook(Long bookId, Long patronId) {

    Optional<BorrowingRecord> record = borrowingRecordRepository.findByBookIdAndPatronIdAndReturnDateIsNull(bookId,
        patronId);
    if (record.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrowing record not found");
    }
    record.get().setReturnDate(LocalDate.now());
    borrowingRecordRepository.save(record.get());
    return record.get();

  }
}
