package org.builder.functionsequence;

public class FunctionSequenceException extends Exception{
    public FunctionSequenceException(String message, Throwable throwable) {
        super(message, throwable);
    }

    public FunctionSequenceException(String message) {
        super(message);
    }
}
