package org.sid.bookmanagment.repository;


import org.sid.bookmanagment.models.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author ,Long> {
    boolean existsById(Integer id);
    void deleteById(Integer id);

}
