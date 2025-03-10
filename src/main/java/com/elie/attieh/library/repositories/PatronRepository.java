package com.elie.attieh.library.repositories;

import com.elie.attieh.library.models.Patron;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatronRepository extends CrudRepository<Patron, Long> {
}
