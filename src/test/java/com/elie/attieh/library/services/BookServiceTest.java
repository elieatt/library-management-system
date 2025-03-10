package com.elie.attieh.library.services;

import com.elie.attieh.library.dtos.book.BookCreateDTO;
import com.elie.attieh.library.dtos.book.BookUpdateDTO;
import com.elie.attieh.library.models.Book;
import com.elie.attieh.library.repositories.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BookServiceTest {

  @Mock
  private BookRepository bookRepository;

  @InjectMocks
  private BookService bookService;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testGetAllBooks() {

    Book book1 = new Book();
    book1.setId(1L);
    book1.setTitle("Book 1");
    Book book2 = new Book();
    book2.setId(2L);
    book2.setTitle("Book 2");

    List<Book> books = Arrays.asList(book1, book2);

    when(bookRepository.findAll()).thenReturn(books);

    Iterable<Book> result = bookService.getAllBooks();

    assertNotNull(result);
    assertEquals(2, ((List<Book>) result).size());
    assertTrue(((List<Book>) result).contains(book1));
    assertTrue(((List<Book>) result).contains(book2));
    verify(bookRepository, times(1)).findAll();
  }

  @Test
  void testGetBookById_BookExists() {
    Long bookId = 1L;
    Book book = new Book();
    book.setId(bookId);
    when(bookRepository.findById(bookId)).thenReturn(Optional.of(book));

    Optional<Book> result = bookService.getBookById(bookId);
    assertTrue(result.isPresent());
    assertEquals(bookId, result.get().getId());
  }

  @Test
  void testGetBookById_BookNotFound() {
    Long bookId = 1L;
    when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

    Optional<Book> result = bookService.getBookById(bookId);
    assertFalse(result.isPresent());
  }

  @Test
  void testAddBook() {
    BookCreateDTO bookCreateDTO = new BookCreateDTO("Test Title", "Test Author", 2021, "1234567890");
    Book book = new Book();
    book.setTitle(bookCreateDTO.getTitle());
    book.setAuthor(bookCreateDTO.getAuthor());
    book.setPublicationYear(bookCreateDTO.getPublicationYear());
    book.setIsbn(bookCreateDTO.getIsbn());

    when(bookRepository.save(any(Book.class))).thenReturn(book);

    Book result = bookService.addBook(bookCreateDTO);
    assertNotNull(result);
    assertEquals(bookCreateDTO.getTitle(), result.getTitle());
  }

  @Test
  void testUpdateBook_BookExists() {
    Long bookId = 1L;
    BookUpdateDTO bookUpdateDTO = new BookUpdateDTO("Updated Title", "Updated Author", 2022, "0987654321");
    Book existingBook = new Book();
    existingBook.setId(bookId);
    existingBook.setTitle("Old Title");
    existingBook.setAuthor("Old Author");

    when(bookRepository.findById(bookId)).thenReturn(Optional.of(existingBook));
    when(bookRepository.save(any(Book.class))).thenReturn(existingBook);

    Book result = bookService.updateBook(bookId, bookUpdateDTO);
    assertEquals("Updated Title", result.getTitle());
    assertEquals("Updated Author", result.getAuthor());
  }

  @Test
  void testUpdateBook_BookNotFound() {
    Long bookId = 1L;
    BookUpdateDTO bookUpdateDTO = new BookUpdateDTO("Updated Title", "Updated Author", 2022, "0987654321");

    when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

    assertThrows(ResponseStatusException.class, () -> {
      bookService.updateBook(bookId, bookUpdateDTO);
    });
  }

  @Test
  void testDeleteBook_Success() {
    Long bookId = 1L;
    Book book = new Book();
    book.setId(bookId);

    when(bookRepository.findById(bookId)).thenReturn(Optional.of(book));

    bookService.deleteBook(bookId);
    verify(bookRepository, times(1)).deleteById(bookId);
  }

  @Test
  void testDeleteBook_BookNotFound() {
    Long bookId = 1L;

    when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

    assertThrows(ResponseStatusException.class, () -> {
      bookService.deleteBook(bookId);
    });
  }
}
