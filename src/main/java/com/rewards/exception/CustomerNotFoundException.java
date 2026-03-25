package com.rewards.exception;

/**
 * Custom exception thrown when a customer with the specified ID is not found.
 */
public class CustomerNotFoundException extends RuntimeException {

    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message detailed error message
     */
    public CustomerNotFoundException(String message) {
        super(message);
    }
}