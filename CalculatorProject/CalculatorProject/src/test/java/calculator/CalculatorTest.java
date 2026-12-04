package calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автоматизовані тести класу Calculator (JUnit 5).
 */
class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testAddition() throws InvalidInputException {
        assertEquals(10.0, calculator.add(5.0, 5.0), 0.000001);
    }

    @Test
    void testSubtraction() throws InvalidInputException {
        assertEquals(5.0, calculator.subtract(10.0, 5.0), 0.000001);
    }

    @Test
    void testMultiplication() throws InvalidInputException {
        assertEquals(20.0, calculator.multiply(4.0, 5.0), 0.000001);
    }

    @Test
    void testDivision() throws InvalidInputException {
        assertEquals(5.0, calculator.divide(10.0, 2.0), 0.000001);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10.0, 0.0)
        );
    }

    @Test
    void testInvalidInputNaN() {
        assertThrows(
                InvalidInputException.class,
                () -> calculator.add(Double.NaN, 5.0)
        );
    }

    @Test
    void testInvalidInputInfinity() {
        assertThrows(
                InvalidInputException.class,
                () -> calculator.multiply(Double.POSITIVE_INFINITY, 2.0)
        );
    }

    @Test
    void testTextInsteadOfNumber() {
        assertThrows(
                NumberFormatException.class,
                () -> Double.parseDouble("hello")
        );
    }
}
