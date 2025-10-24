package org.cinemaHub.exceptions;

public class DirectorNotFound extends RuntimeException {
    public DirectorNotFound(String message) {
        super(message);
    }
}
