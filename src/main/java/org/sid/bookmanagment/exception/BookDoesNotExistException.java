package org.sid.bookmanagment.exception;

public class BookDoesNotExistException extends Exception {
    public BookDoesNotExistException(Integer bookId) {
        super("the book with id"+bookId+"does not exist");
    }
}
