package calculator;

/**
 * Власне виключення для некоректних вхідних значень.
 */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
