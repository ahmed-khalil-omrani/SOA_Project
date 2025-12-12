package org.sid.bookmanagment.exception;

public class AccountExistException extends Exception {
    public AccountExistException(String email) {
        super("user with emailAdress " + email + " already exist");
    }
}
