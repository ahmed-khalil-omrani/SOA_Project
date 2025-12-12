package org.sid.bookmanagment.services;

import org.sid.bookmanagment.dto.CreateBookRequest;
import org.sid.bookmanagment.exception.BookNotFoundException;
import org.sid.bookmanagment.models.Author;
import org.sid.bookmanagment.models.Book;
import org.sid.bookmanagment.repository.AuthorRepository;
import org.sid.bookmanagment.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class BookServiceTest {

    @Autowired
    private BookRepository bookRep;
    private AuthorRepository authRep;
    public void saveBook(CreateBookRequest request) {
        System.out.println(request);
        Author author= authRep.findById(request.getAuthorId()).orElseThrow(()->new RuntimeException("Author not found"));
        System.out.println("the author="+author);
        Book book=new Book();
        book.setPrice(request.getPrice());
        //book.setCategory(request.getCategory());
        book.setIsbn(request.getIsbn());
        book.setQuantity(request.getQuantity());
        book.setTitle(request.getTitle());
        book.setAuthor(author);
        Book saved=bookRep.save(book);
    }

    public int Invocatory(String catigory)  {

        if ( bookRep.countByCategory(catigory)==0) {throw new BookNotFoundException(catigory);
        }
        return bookRep.countByCategory(catigory);
    }

    public void update() {
        for (Book b : bookRep.findAll()) {
            double newPrice = (b.getPrice() * 10) / 100;
            b.setPrice(newPrice);
            bookRep.saveAll(bookRep.findAll());
        }
    }

    public void deleteBook(String isbn) {
        bookRep.deleteByIsbn(isbn);

    }

    public List<Book> getAllBooks(){
        return bookRep.findAll();
    }
}
