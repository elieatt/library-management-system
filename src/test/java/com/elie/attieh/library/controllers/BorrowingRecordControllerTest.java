package com.elie.attieh.library.controllers;

import com.elie.attieh.library.models.BorrowingRecord;
import com.elie.attieh.library.services.BorrowingRecordService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class BorrowingRecordControllerTest {

  @Mock
  private BorrowingRecordService borrowingRecordService;

  @InjectMocks
  private BorrowingRecordController borrowingRecordController;

  private MockMvc mockMvc;

  private BorrowingRecord borrowingRecord;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    mockMvc = MockMvcBuilders.standaloneSetup(borrowingRecordController).build();

    borrowingRecord = new BorrowingRecord();
    borrowingRecord.setId(1L);
    borrowingRecord.setBookId(1L);
    borrowingRecord.setPatronId(1L);
    borrowingRecord.setBorrowDate(LocalDate.of(2025, 3, 10));
    borrowingRecord.setReturnDate(null);
  }

  @Test
  void testBorrowBook() throws Exception {
    when(borrowingRecordService.borrowBook(anyLong(), anyLong())).thenReturn(borrowingRecord);

    mockMvc.perform(post("/api/borrow/{bookId}/patron/{patronId}", 1L, 1L))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.bookId").value(1))
        .andExpect(jsonPath("$.patronId").value(1))
        .andExpect(jsonPath("$.borrowDate[0]").value(2025))
        .andExpect(jsonPath("$.borrowDate[1]").value(3))
        .andExpect(jsonPath("$.borrowDate[2]").value(10))
        .andExpect(jsonPath("$.returnDate").isEmpty());

    verify(borrowingRecordService, times(1)).borrowBook(1L, 1L);
  }

  @Test
  void testReturnBook() throws Exception {
    borrowingRecord.setReturnDate(LocalDate.of(2025, 3, 15));

    when(borrowingRecordService.returnBook(anyLong(), anyLong())).thenReturn(borrowingRecord);

    mockMvc.perform(put("/api/return/{bookId}/patron/{patronId}", 1L, 1L))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.bookId").value(1))
        .andExpect(jsonPath("$.patronId").value(1))
        .andExpect(jsonPath("$.borrowDate[0]").value(2025))
        .andExpect(jsonPath("$.borrowDate[1]").value(3))
        .andExpect(jsonPath("$.borrowDate[2]").value(10))
        .andExpect(jsonPath("$.returnDate[0]").value(2025))
        .andExpect(jsonPath("$.returnDate[1]").value(3))
        .andExpect(jsonPath("$.returnDate[2]").value(15));

    verify(borrowingRecordService, times(1)).returnBook(1L, 1L);
  }
}
