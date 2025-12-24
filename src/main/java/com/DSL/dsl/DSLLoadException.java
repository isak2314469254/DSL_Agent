package com.DSL.dsl;

public class DSLLoadException extends RuntimeException {
    public DSLLoadException(String message) {
        super(message);
    }
    public DSLLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
