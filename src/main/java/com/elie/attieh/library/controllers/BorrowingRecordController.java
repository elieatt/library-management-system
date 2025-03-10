package com.elie.attieh.library.controllers;

import com.elie.attieh.library.models.BorrowingRecord;
import com.elie.attieh.library.services.BorrowingRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BorrowingRecordController {
    @Autowired
    private BorrowingRecordService borrowingRecordService;

    @PostMapping("/borrow/{bookId}/patron/{patronId}")
    public BorrowingRecord borrowBook(@PathVariable("bookId") Long bookId, @PathVariable("patronId") Long patronId) {
        return borrowingRecordService.borrowBook(bookId, patronId);
    }

    @PutMapping("/return/{bookId}/patron/{patronId}")
    public BorrowingRecord returnBook(@PathVariable("bookId") Long bookId,
            @PathVariable("patronId") Long patronId) {
        return borrowingRecordService.returnBook(bookId, patronId);

    }
}
