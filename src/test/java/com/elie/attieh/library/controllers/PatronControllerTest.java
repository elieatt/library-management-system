package com.elie.attieh.library.controllers;

import com.elie.attieh.library.dtos.patron.PatronCreateDTO;
import com.elie.attieh.library.dtos.patron.PatronUpdateDTO;
import com.elie.attieh.library.models.Patron;
import com.elie.attieh.library.services.PatronService;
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
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class PatronControllerTest {

  @Mock
  private PatronService patronService;

  @InjectMocks
  private PatronController patronController;

  private MockMvc mockMvc;
  private ObjectMapper objectMapper;

  private Patron patron;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    mockMvc = MockMvcBuilders.standaloneSetup(patronController).build();
    objectMapper = new ObjectMapper();

    patron = new Patron();
    patron.setId(1L);
    patron.setName("Elie Attieh");
    patron.setContactInfo("elie@elie.com");
  }

  // Test for getAllPatrons
  @Test
  void testGetAllPatrons() throws Exception {
    when(patronService.getAllPatrons()).thenReturn(List.of(patron));

    mockMvc.perform(get("/api/patrons"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].id").value(1))
        .andExpect(jsonPath("$[0].name").value("Elie Attieh"))
        .andExpect(jsonPath("$[0].contactInfo").value("elie@elie.com"));

    verify(patronService, times(1)).getAllPatrons();
  }

  // Test for getPatronById - Patron exists
  @Test
  void testGetPatronById_Found() throws Exception {
    when(patronService.getPatronById(1L)).thenReturn(Optional.of(patron));

    mockMvc.perform(get("/api/patrons/{id}", 1L))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.name").value("Elie Attieh"))
        .andExpect(jsonPath("$.contactInfo").value("elie@elie.com"));

    verify(patronService, times(1)).getPatronById(1L);
  }

  // Test for getPatronById - Patron not found
  @Test
  void testGetPatronById_NotFound() throws Exception {
    when(patronService.getPatronById(1L)).thenReturn(Optional.empty());

    mockMvc.perform(get("/api/patrons/{id}", 1L))
        .andExpect(status().isNotFound());

    verify(patronService, times(1)).getPatronById(1L);
  }

  // Test for addPatron
  @Test
  void testAddPatron() throws Exception {
    PatronCreateDTO patronCreateDTO = new PatronCreateDTO();
    patronCreateDTO.setName("Elie Attieh");
    patronCreateDTO.setContactInfo("elie@elie.com");

    when(patronService.addPatron(any(PatronCreateDTO.class))).thenReturn(patron);

    mockMvc.perform(post("/api/patrons")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(patronCreateDTO)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.name").value("Elie Attieh"))
        .andExpect(jsonPath("$.contactInfo").value("elie@elie.com"));

    verify(patronService, times(1)).addPatron(any(PatronCreateDTO.class));
  }

  // Test for updatePatron
  @Test
  void testUpdatePatron() throws Exception {
    PatronUpdateDTO patronUpdateDTO = new PatronUpdateDTO();
    patronUpdateDTO.setName("Elie Updated");
    patronUpdateDTO.setContactInfo("elie@updated.com");

    when(patronService.updatePatron(eq(1L), any(PatronUpdateDTO.class))).thenReturn(patron);

    mockMvc.perform(put("/api/patrons/{id}", 1L)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(patronUpdateDTO)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.name").value("Elie Attieh"))
        .andExpect(jsonPath("$.contactInfo").value("elie@elie.com"));

    verify(patronService, times(1)).updatePatron(eq(1L), any(PatronUpdateDTO.class));
  }

  // Test for deletePatron
  @Test
  void testDeletePatron() throws Exception {
    doNothing().when(patronService).deletePatron(1L);

    mockMvc.perform(delete("/api/patrons/{id}", 1L))
        .andExpect(status().isNoContent());

    verify(patronService, times(1)).deletePatron(1L);
  }
}
