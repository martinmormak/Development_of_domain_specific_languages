package org.exceptions;

public class MethodChainingBuilderException  extends RuntimeException {

    public MethodChainingBuilderException(String message){
        super(message);
    }

    public MethodChainingBuilderException(String message, Throwable cause){
        super(message, cause);
    }

}
