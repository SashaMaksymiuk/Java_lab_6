package ua.exception;

/**
 * Власний клас виключення для обробки некоректних або неповних даних.
 */
public class InvalidDataException extends Exception {

    public InvalidDataException(String message) {
        super(message);
    }

    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}