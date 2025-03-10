package com.elie.attieh.library.repositories;

import com.elie.attieh.library.models.BorrowingRecord;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowingRecordRepository extends CrudRepository<BorrowingRecord, Long> {
  // Custom method to check if a book is currently borrowed.
  Boolean existsByBookIdAndReturnDateIsNull(Long bookId);

  // Custom method to find the correct record to return
  Optional<BorrowingRecord> findByBookIdAndPatronIdAndReturnDateIsNull(Long bookId, Long PatronId);
}
