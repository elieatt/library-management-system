package com.elie.attieh.library.services;

import com.elie.attieh.library.models.BorrowingRecord;
import com.elie.attieh.library.repositories.BorrowingRecordRepository;
import com.elie.attieh.library.models.Book;
import com.elie.attieh.library.models.Patron;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

class BorrowingRecordServiceTest {

  @Mock
  private BorrowingRecordRepository borrowingRecordRepository;

  @Mock
  private BookService bookService;

  @Mock
  private PatronService patronService;

  @InjectMocks
  private BorrowingRecordService borrowingRecordService;

  private Book book;
  private Patron patron;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);

    book = new Book();
    book.setId(1L);
    book.setTitle("Sample Book");
    book.setAuthor("Author");

    patron = new Patron();
    patron.setId(1L);
    patron.setName("Sample Patron");
    patron.setContactInfo("12345");
  }

  @Test
  void testGetAllBorrowingRecords() {
    BorrowingRecord record1 = new BorrowingRecord(1L, 1L, LocalDate.now(), null);
    BorrowingRecord record2 = new BorrowingRecord(2L, 2L, LocalDate.now(), null);
    when(borrowingRecordRepository.findAll()).thenReturn(List.of(record1, record2));

    Iterable<BorrowingRecord> records = borrowingRecordService.getAllBorrowingRecords();

    assertNotNull(records);
    assertEquals(2, ((List<BorrowingRecord>) records).size());
    verify(borrowingRecordRepository, times(1)).findAll();
  }

  @Test
  void testGetBorrowingRecordById_Found() {
    BorrowingRecord record = new BorrowingRecord(1L, 1L, LocalDate.now(), null);
    when(borrowingRecordRepository.findById(1L)).thenReturn(Optional.of(record));

    Optional<BorrowingRecord> result = borrowingRecordService.getBorrowingRecordById(1L);

    assertTrue(result.isPresent());
    assertEquals(record, result.get());
    verify(borrowingRecordRepository, times(1)).findById(1L);
  }

  // Test for getBorrowingRecordById - Record not found
  @Test
  void testGetBorrowingRecordById_NotFound() {
    when(borrowingRecordRepository.findById(anyLong())).thenReturn(Optional.empty());

    Optional<BorrowingRecord> result = borrowingRecordService.getBorrowingRecordById(1L);

    assertFalse(result.isPresent());
    verify(borrowingRecordRepository, times(1)).findById(anyLong());
  }

  @Test
  void testBorrowBook_Success() {
    when(bookService.getBookById(1L)).thenReturn(Optional.of(book));
    when(patronService.getPatronById(1L)).thenReturn(Optional.of(patron));
    when(borrowingRecordRepository.existsByBookIdAndReturnDateIsNull(1L)).thenReturn(false);
    when(borrowingRecordRepository.save(any(BorrowingRecord.class)))
        .thenReturn(new BorrowingRecord(1L, 1L, LocalDate.now(), null));

    BorrowingRecord record = borrowingRecordService.borrowBook(1L, 1L);

    assertNotNull(record);
    assertEquals(book.getId(), record.getBookId());
    assertEquals(patron.getId(), record.getPatronId());
    verify(borrowingRecordRepository, times(1)).save(any(BorrowingRecord.class));
  }

  @Test
  void testBorrowBook_BookNotFound() {
    when(bookService.getBookById(1L)).thenReturn(Optional.empty());

    ResponseStatusException thrown = assertThrows(ResponseStatusException.class,
        () -> borrowingRecordService.borrowBook(1L, 1L));

    assertEquals(HttpStatus.NOT_FOUND.value(), thrown.getStatusCode().value());
    assertEquals("Book with id 1 not found", thrown.getReason());
  }

  @Test
  void testBorrowBook_PatronNotFound() {
    when(bookService.getBookById(1L)).thenReturn(Optional.of(book));
    when(patronService.getPatronById(1L)).thenReturn(Optional.empty());

    ResponseStatusException thrown = assertThrows(ResponseStatusException.class,
        () -> borrowingRecordService.borrowBook(1L, 1L));

    assertEquals(HttpStatus.NOT_FOUND.value(), thrown.getStatusCode().value());
    assertEquals("Patron with id 1 not found", thrown.getReason());
  }

  @Test
  void testBorrowBook_BookAlreadyBorrowed() {
    when(bookService.getBookById(1L)).thenReturn(Optional.of(book));
    when(patronService.getPatronById(1L)).thenReturn(Optional.of(patron));
    when(borrowingRecordRepository.existsByBookIdAndReturnDateIsNull(1L)).thenReturn(true);

    ResponseStatusException thrown = assertThrows(ResponseStatusException.class,
        () -> borrowingRecordService.borrowBook(1L, 1L));

    assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.value(), thrown.getStatusCode().value());
    assertEquals("Book is already borrowed", thrown.getReason());
  }

  @Test
  void testReturnBook_Success() {
    BorrowingRecord record = new BorrowingRecord(1L, 1L, LocalDate.now(), null);
    when(borrowingRecordRepository.findByBookIdAndPatronIdAndReturnDateIsNull(1L, 1L)).thenReturn(Optional.of(record));
    when(borrowingRecordRepository.save(any(BorrowingRecord.class))).thenReturn(record);

    BorrowingRecord returnedRecord = borrowingRecordService.returnBook(1L, 1L);

    assertNotNull(returnedRecord);
    assertNotNull(returnedRecord.getReturnDate());
    verify(borrowingRecordRepository, times(1)).save(any(BorrowingRecord.class));
  }

  @Test
  void testReturnBook_NotFound() {
    when(borrowingRecordRepository.findByBookIdAndPatronIdAndReturnDateIsNull(1L, 1L)).thenReturn(Optional.empty());

    ResponseStatusException thrown = assertThrows(ResponseStatusException.class,
        () -> borrowingRecordService.returnBook(1L, 1L));

    assertEquals(HttpStatus.NOT_FOUND.value(), thrown.getStatusCode().value());
    assertEquals("Borrowing record not found", thrown.getReason());
  }
}
