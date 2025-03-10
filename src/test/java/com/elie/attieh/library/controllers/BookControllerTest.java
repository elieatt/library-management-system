package com.elie.attieh.library.controllers;

import com.elie.attieh.library.dtos.book.BookCreateDTO;
import com.elie.attieh.library.dtos.book.BookUpdateDTO;
import com.elie.attieh.library.models.Book;
import com.elie.attieh.library.services.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class BookControllerTest {

  @Mock
  private BookService bookService;

  @InjectMocks
  private BookController bookController;

  private MockMvc mockMvc;
  private ObjectMapper objectMapper;

  private Book book;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    mockMvc = MockMvcBuilders.standaloneSetup(bookController).build();
    objectMapper = new ObjectMapper();

    book = new Book();
    book.setId(1L);
    book.setTitle("Sample Book");
    book.setAuthor("Author");
  }

  // Test for createBook
  @Test
  void testCreateBook() throws Exception {
    BookCreateDTO bookCreateDTO = new BookCreateDTO();
    bookCreateDTO.setTitle("Sample Book");
    bookCreateDTO.setAuthor("Author");
    bookCreateDTO.setPublicationYear(2321);
    bookCreateDTO.setIsbn("21031290");
    when(bookService.addBook(any(BookCreateDTO.class))).thenReturn(book);

    mockMvc.perform(post("/api/books")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(bookCreateDTO)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.title").value("Sample Book"))
        .andExpect(jsonPath("$.author").value("Author"));

    verify(bookService, times(1)).addBook(any(BookCreateDTO.class));
  }

  // Test for updateBook
  @Test
  void testUpdateBook() throws Exception {
    BookUpdateDTO bookUpdateDTO = new BookUpdateDTO();

    when(bookService.updateBook(eq(1L), any(BookUpdateDTO.class))).thenReturn(book);

    mockMvc.perform(put("/api/books/{id}", 1L)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(bookUpdateDTO)))
        .andExpect(status().isOk()) // Verify status
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.title").value("Sample Book"))
        .andExpect(jsonPath("$.author").value("Author"));

    verify(bookService, times(1)).updateBook(eq(1L), any(BookUpdateDTO.class));
  }

  // Test for getAllBooks
  @Test
  void testGetAllBooks() throws Exception {
    when(bookService.getAllBooks()).thenReturn(List.of(book));

    mockMvc.perform(get("/api/books"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].id").value(1))
        .andExpect(jsonPath("$[0].title").value("Sample Book"))
        .andExpect(jsonPath("$[0].author").value("Author"));

    verify(bookService, times(1)).getAllBooks();
  }

  // Test for getBookById - Book exists
  @Test
  void testGetBookById_Found() throws Exception {
    when(bookService.getBookById(1L)).thenReturn(Optional.of(book));

    mockMvc.perform(get("/api/books/{id}", 1L))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.title").value("Sample Book"))
        .andExpect(jsonPath("$.author").value("Author"));

    verify(bookService, times(1)).getBookById(1L);
  }

  // Test for getBookById - Book not found
  @Test
  void testGetBookById_NotFound() throws Exception {
    when(bookService.getBookById(1L)).thenReturn(Optional.empty());

    mockMvc.perform(get("/api/books/{id}", 1L))
        .andExpect(status().isNotFound());

    verify(bookService, times(1)).getBookById(1L);
  }

  // Test for deleteBook
  @Test
  void testDeleteBook() throws Exception {
    doNothing().when(bookService).deleteBook(1L);

    mockMvc.perform(delete("/api/books/{id}", 1L))
        .andExpect(status().isNoContent());

    verify(bookService, times(1)).deleteBook(1L);
  }
}
