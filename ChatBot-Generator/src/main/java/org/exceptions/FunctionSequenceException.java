package org.exceptions;

public class FunctionSequenceException extends RuntimeException {
    public FunctionSequenceException(String message, Throwable throwable) {
        super(message, throwable);
    }

    public FunctionSequenceException(String message) {
        super(message);
    }
}
