package com.elie.attieh.library.services;

import com.elie.attieh.library.dtos.patron.PatronCreateDTO;
import com.elie.attieh.library.dtos.patron.PatronUpdateDTO;
import com.elie.attieh.library.models.Patron;
import com.elie.attieh.library.repositories.PatronRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class PatronService {
  @Autowired
  private PatronRepository patronRepository;

  public Iterable<Patron> getAllPatrons() {
    return patronRepository.findAll();
  }

  @Cacheable(value = "patrons", key = "#root.args[0]", unless = "#result == null")
  public Optional<Patron> getPatronById(Long id) {
    return patronRepository.findById(id);
  }

  public Patron addPatron(PatronCreateDTO dto) {
    Patron patron = new Patron();
    patron.setName(dto.getName());
    patron.setContactInfo(dto.getContactInfo());
    return patronRepository.save(patron);
  }

  @CacheEvict(value = "patrons", key = "#root.args[0]")
  public Patron updatePatron(Long id, PatronUpdateDTO dto) {
    return patronRepository.findById(id).map(patron -> {
      if (dto.getName() != null) {
        patron.setName(dto.getName());
      }
      if (dto.getContactInfo() != null) {
        patron.setContactInfo(dto.getContactInfo());
      }
      return patronRepository.save(patron);
    }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patron with id " + id + " not found"));
  }

  @CacheEvict(value = "patrons", key = "#root.args[0]")
  public void deletePatron(Long id) {
    Optional<Patron> patron = this.getPatronById(id);
    if (patron.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patron with id " + id + " not found");
    }
    patronRepository.deleteById(id);
  }
}
