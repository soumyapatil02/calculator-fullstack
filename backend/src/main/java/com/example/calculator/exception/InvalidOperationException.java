package com.example.calculator.exception;

/**
 * Custom exception for invalid calculator operations
 */
public class InvalidOperationException extends Exception {
    
    public InvalidOperationException(String message) {
        super(message);
    }

    public InvalidOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}