package com.rewards.exception;

/**
 * Custom exception thrown when a transaction request contains invalid data.
 */
public class InvalidTransactionException extends RuntimeException {

    /**
     * Constructs a new exception with the provided detail message.
     *
     * @param message error message indicating why the request is invalid
     */
    public InvalidTransactionException(String message) {
        super(message);
    }
}