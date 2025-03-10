package com.elie.attieh.library.services;

import com.elie.attieh.library.dtos.patron.PatronCreateDTO;
import com.elie.attieh.library.dtos.patron.PatronUpdateDTO;
import com.elie.attieh.library.models.Patron;
import com.elie.attieh.library.repositories.PatronRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

class PatronServiceTest {

  @Mock
  private PatronRepository patronRepository;

  @InjectMocks
  private PatronService patronService;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testGetAllPatrons() {
    Patron patron = new Patron();
    patron.setId(1L);
    patron.setName("Elie Attieh");
    patron.setContactInfo("elie@elie.com");

    // Arrange
    when(patronRepository.findAll()).thenReturn(List.of(patron));

    // Act
    Iterable<Patron> patrons = patronService.getAllPatrons();

    // Assert
    assertNotNull(patrons);
    assertTrue(patrons.iterator().hasNext());
    verify(patronRepository, times(1)).findAll();
  }

  @Test
  void testGetPatronById_Success() {
    Patron patron = new Patron();
    patron.setId(1L);
    patron.setName("Elie Attieh");
    patron.setContactInfo("elie@elie.com");

    // Arrange
    when(patronRepository.findById(anyLong())).thenReturn(Optional.of(patron));

    // Act
    Optional<Patron> result = patronService.getPatronById(1L);

    // Assert
    assertTrue(result.isPresent());
    assertEquals(patron.getId(), result.get().getId());
    verify(patronRepository, times(1)).findById(anyLong());
  }

  @Test
  void testGetPatronById_NotFound() {
    // Arrange
    when(patronRepository.findById(anyLong())).thenReturn(Optional.empty());

    // Act & Assert
    Optional<Patron> result = patronService.getPatronById(1L);
    assertFalse(result.isPresent());

  }

  @Test
  void testAddPatron() {
    Patron patron = new Patron();
    patron.setId(1L);
    patron.setName("Elie Attieh");
    patron.setContactInfo("elie@elie.com");

    PatronCreateDTO patronCreateDTO = new PatronCreateDTO("Elie Attieh", "elie@elie.com");

    // Arrange
    when(patronRepository.save(any(Patron.class))).thenReturn(patron);

    // Act
    Patron result = patronService.addPatron(patronCreateDTO);

    // Assert
    assertNotNull(result);
    assertEquals("Elie Attieh", result.getName());
    assertEquals("elie@elie.com", result.getContactInfo());
    verify(patronRepository, times(1)).save(any(Patron.class));
  }

  @Test
  void testUpdatePatron_Success() {
    Patron patron = new Patron();
    patron.setId(1L);
    patron.setName("Elie Attieh");
    patron.setContactInfo("elie@elie.com");

    PatronUpdateDTO patronUpdateDTO = new PatronUpdateDTO("elie updated", "elie@updated.com");

    // Arrange
    when(patronRepository.findById(anyLong())).thenReturn(Optional.of(patron));
    when(patronRepository.save(any(Patron.class))).thenReturn(patron);

    // Act
    Patron result = patronService.updatePatron(1L, patronUpdateDTO);

    // Assert
    assertNotNull(result);
    assertEquals("elie updated", result.getName());
    assertEquals("elie@updated.com", result.getContactInfo());
    verify(patronRepository, times(1)).findById(anyLong());
    verify(patronRepository, times(1)).save(any(Patron.class));
  }

  @Test
  void testUpdatePatron_NotFound() {
    PatronUpdateDTO patronUpdateDTO = new PatronUpdateDTO("elie updated", "elie@updated.com");

    // Arrange
    when(patronRepository.findById(anyLong())).thenReturn(Optional.empty());

    // Act & Assert
    ResponseStatusException thrown = assertThrows(ResponseStatusException.class,
        () -> patronService.updatePatron(1L, patronUpdateDTO));
    assertEquals(HttpStatus.NOT_FOUND, thrown.getStatusCode());
    assertEquals("Patron with id 1 not found", thrown.getReason());
    verify(patronRepository, times(1)).findById(anyLong());
  }

  @Test
  void testDeletePatron_Success() {
    Patron patron = new Patron();
    patron.setId(1L);
    patron.setName("Elie Attieh");
    patron.setContactInfo("elie@elie.com");

    // Arrange
    when(patronRepository.findById(anyLong())).thenReturn(Optional.of(patron));

    // Act
    patronService.deletePatron(1L);

    // Assert
    verify(patronRepository, times(1)).deleteById(anyLong());
  }

  @Test
  void testDeletePatron_NotFound() {
    // Arrange
    when(patronRepository.findById(anyLong())).thenReturn(Optional.empty());

    // Act & Assert
    ResponseStatusException thrown = assertThrows(ResponseStatusException.class, () -> patronService.deletePatron(1L));
    assertEquals(HttpStatus.NOT_FOUND, thrown.getStatusCode());
    assertEquals("Patron with id 1 not found", thrown.getReason());
    verify(patronRepository, times(1)).findById(anyLong());
  }
}
