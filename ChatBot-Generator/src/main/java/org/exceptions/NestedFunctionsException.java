package org.exceptions;

public class NestedFunctionsException extends RuntimeException {
    public NestedFunctionsException(String message, Throwable throwable) {
        super(message, throwable);
    }

    public NestedFunctionsException(String message) {
        super(message);
    }
}
