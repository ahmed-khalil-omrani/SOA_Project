package org.sid.bookmanagment.exception;

public class AccountIdDoesNotExisitException extends Exception {
    public AccountIdDoesNotExisitException(Long userId) {
        super("user with id " + userId + " does not exist");
    }
}
