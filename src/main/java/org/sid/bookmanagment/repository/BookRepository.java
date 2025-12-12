package org.sid.bookmanagment.repository;

import org.sid.bookmanagment.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long> {
    boolean existsByTitle(String title);
    void deleteByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    List<Book> findBooksByBuyersId(Long id);
    Book findBooksById(Integer id);
}
