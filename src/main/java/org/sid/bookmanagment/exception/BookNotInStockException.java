package org.sid.bookmanagment.exception;

public class BookNotInStockException extends Exception {

    // Constructor name fixed: matches the class name
    public BookNotInStockException() {
        super("Book not in the stock");
    }
}
