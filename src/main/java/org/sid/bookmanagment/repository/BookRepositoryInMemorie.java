/*package org.sid.bookmanagment.repository;

import org.sid.bookmanagment.models.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepositoryInMemorie {
    List<Book> books=new ArrayList<>();
    public void addBook(Book b){
        books.add(b);
    }
    public Book get(int id){
        for(Book b:books){
            if(b.getId()==id){return b ;}
        }return null;
    }
    public Boolean SearchTitle(String title){
        for(Book b:books){
            if(b.getTitle()==title){return true ;}
        }return false;
    }
    public int SearchCategory(String category){
        int i=0;
        System.out.println(category);
        for(Book b:books){
            if(b.getCategory().equals(category)){i++;}
        }return i;
    }
    public List<Book>getAll(){
        return books;
    }
    public Boolean UpdatePrice(double price,int id){
        for(Book b:books){
            if(b.getId()==id){
                b.setPrice(price);
                return true ;}
        }return false;
    }
    public Boolean Delete(String isbn){
        for(Book b:books){
            if(b.getIsbn().equals(isbn)){
                books.remove(b);
                }
        }return false;
    }
}
*/