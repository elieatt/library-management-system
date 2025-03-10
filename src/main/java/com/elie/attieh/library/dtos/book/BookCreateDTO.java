package com.elie.attieh.library.dtos.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class BookCreateDTO {

  @NotBlank(message = "title is mandatory")
  @Size(min = 2, max = 255, message = "title must be between 2 and 255 characters")
  private String title;

  @NotBlank(message = "author is mandatory")
  @Size(min = 2, max = 100, message = "author must be between 2 and 100 characters")
  private String author;

  @Positive(message = "publicationYear must be a positive number")
  private int publicationYear;

  @NotBlank(message = "isbn is mandatory")
  @Size(min = 1, max = 13, message = "isbn must be between 1 and 13 characters")
  private String isbn;

  // )
  // Constructors
  public BookCreateDTO() {
  }

  public BookCreateDTO(String title, String author, int publicationYear, String isbn) {
    this.title = title;
    this.author = author;
    this.publicationYear = publicationYear;
    this.isbn = isbn;

  }

  // Getters and Setters
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public int getPublicationYear() {
    return publicationYear;
  }

  public void setPublicationYear(int publicationYear) {
    this.publicationYear = publicationYear;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }

}
