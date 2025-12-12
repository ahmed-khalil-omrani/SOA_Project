package org.sid.bookmanagment.exception;

    public class AccountEmailDoesNotExistException extends Exception {
        public AccountEmailDoesNotExistException(String email) {
            super("user with emailAdress " + email + " does not exist");
        }
}
