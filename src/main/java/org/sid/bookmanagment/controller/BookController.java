package org.sid.bookmanagment.controller;

import jakarta.validation.Valid;
import org.sid.bookmanagment.dto.CreateAuthorRequest;
import org.sid.bookmanagment.dto.CreateBookRequest;
import org.sid.bookmanagment.models.Book;
import org.sid.bookmanagment.services.AuthorServiceTest;
import org.sid.bookmanagment.services.BookServiceTest;


import org.springframework.web.bind.annotation.*;

import java.util.List;


public class BookController {




    private final BookServiceTest booksv;
    private final AuthorServiceTest authorsv;
    public BookController(BookServiceTest booksv, AuthorServiceTest authorsv){
        this.booksv=booksv;
        this.authorsv = authorsv;
    }

    @PostMapping("/saveBook")

    public void addBook(@RequestBody @Valid CreateBookRequest request){
    booksv.saveBook(request);
    }
    @GetMapping("/inventory")
    public int getAllBooks(@RequestParam String category)
    { return booksv.Invocatory(category);
    }

    @PutMapping("/updateBook")
    public void updatePrice(){
        booksv.update();
    }
    @DeleteMapping("/delete/{isbn}")
    public void deleteBook(@PathVariable String isbn){
        booksv.deleteBook(isbn);
    }
    @GetMapping("/getAll")
    public List<Book> getAll(){
        return booksv.getAllBooks();
    }
    @PostMapping("/author")
    @Valid
    public  void createAuthor(@RequestBody CreateAuthorRequest request){
        authorsv.saveAuthor(request);
    }

}
