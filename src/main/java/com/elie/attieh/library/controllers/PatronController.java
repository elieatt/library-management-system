package com.elie.attieh.library.controllers;

import com.elie.attieh.library.dtos.patron.PatronCreateDTO;
import com.elie.attieh.library.dtos.patron.PatronUpdateDTO;
import com.elie.attieh.library.models.Patron;
import com.elie.attieh.library.services.PatronService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("/api/patrons")
public class PatronController {
    @Autowired
    private PatronService patronService;

    /*********************** GET ALL PATRONS **********************/
    @GetMapping
    public Iterable<Patron> getAllPatrons() {
        return patronService.getAllPatrons();
    }

    /*********************** GET PATRON BY ID **********************/
    @GetMapping("/{id}")
    public Patron getPatronById(@PathVariable("id") Long id) {
        Optional<Patron> patron = patronService.getPatronById(id);
        if (patron.isPresent()) {
            return patron.get();
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patron with id " + id + " not found");

    }

    /*********************** CREATE A NEW PATRON **********************/
    @PostMapping
    public Patron addPatron(@RequestBody @Valid PatronCreateDTO dto) {
        return patronService.addPatron(dto);
    }

    /*********************** UPDATE PATRON BY ID **********************/
    @PutMapping("/{id}")
    public ResponseEntity<Patron> updatePatron(@PathVariable("id") Long id, @Valid @RequestBody PatronUpdateDTO dto) {

        return ResponseEntity.ok(patronService.updatePatron(id, dto));

    }

    /*********************** DELETE PATRON BY ID **********************/
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatron(@PathVariable("id") Long id) {
        patronService.deletePatron(id);
        return ResponseEntity.noContent().build();
    }
}
