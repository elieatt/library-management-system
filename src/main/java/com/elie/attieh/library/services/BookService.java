package com.elie.attieh.library.services;

import com.elie.attieh.library.dtos.book.BookCreateDTO;
import com.elie.attieh.library.dtos.book.BookUpdateDTO;
import com.elie.attieh.library.models.Book;
import com.elie.attieh.library.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class BookService {
  @Autowired
  private BookRepository bookRepository;

  public Iterable<Book> getAllBooks() {
    return bookRepository.findAll();
  }

  @Cacheable(value = "books", key = "#root.args[0]", unless = "#result == null")
  public Optional<Book> getBookById(Long id) {
    return bookRepository.findById(id);
  }

  public Book addBook(BookCreateDTO bookCreateDTO) {
    Book book = new Book();
    book.setTitle(bookCreateDTO.getTitle());
    book.setAuthor(bookCreateDTO.getAuthor());
    book.setPublicationYear(bookCreateDTO.getPublicationYear());
    book.setIsbn(bookCreateDTO.getIsbn());
    return bookRepository.save(book);
  }

  @CacheEvict(value = "books", key = "#root.args[0]")
  public Book updateBook(Long id, BookUpdateDTO bookUpdateDto) {
    return bookRepository.findById(id).map(book -> {
      if (bookUpdateDto.getTitle() != null) {
        book.setTitle(bookUpdateDto.getTitle());
      }
      if (bookUpdateDto.getAuthor() != null) {
        book.setAuthor(bookUpdateDto.getAuthor());
      }
      if (bookUpdateDto.getPublicationYear() != null) {
        book.setPublicationYear(bookUpdateDto.getPublicationYear());
      }
      if (bookUpdateDto.getIsbn() != null) {
        book.setIsbn(bookUpdateDto.getIsbn());
      }
      return bookRepository.save(book);
    }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book with id " + id + " not found"));
  }

  @CacheEvict(value = "books", key = "#root.args[0]")
  public void deleteBook(Long id) {
    Optional<Book> book = this.getBookById(id);
    if (book.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book with id " + id + " not found");
    }
    bookRepository.deleteById(id);
  }
}
