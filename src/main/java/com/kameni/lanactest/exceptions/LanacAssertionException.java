package com.kameni.lanactest.exceptions;

public class LanacAssertionException extends RuntimeException {
    public LanacAssertionException(String message) {
        super(message);
    }
    public LanacAssertionException(Exception e) {
        super(e);
    }


}
