package ma.ensa.jenkinsprojectaws;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void addReturnsSumOfTwoNumbers() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.add(-2, 1));
        assertEquals(0, calculator.add(0, 0));
    }

    @Test
    void subtractReturnsDifference() {
        assertEquals(1, calculator.subtract(3, 2));
        assertEquals(-5, calculator.subtract(-2, 3));
        assertEquals(0, calculator.subtract(4, 4));
    }

    @Test
    void multiplyReturnsProduct() {
        assertEquals(6, calculator.multiply(2, 3));
        assertEquals(0, calculator.multiply(0, 5));
        assertEquals(-6, calculator.multiply(-2, 3));
    }

    @Test
    void divideReturnsQuotient() {
        assertEquals(2.0, calculator.divide(6, 3));
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void divideThrowsArithmeticExceptionWhenDividingByZero() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(1, 0)
        );
        assertEquals("Division by zero is not allowed", exception.getMessage());
    }

    @Test
    void factorialReturnsCorrectValue() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(1, calculator.factorial(1));
        assertEquals(120, calculator.factorial(5));
        assertEquals(3628800, calculator.factorial(10));
    }

    @Test
    void factorialThrowsIllegalArgumentExceptionForNegativeInput() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.factorial(-1)
        );
        assertEquals("Factorial is not defined for negative numbers", exception.getMessage());
    }

    @Test
    void isPrimeIdentifiesPrimesAndNonPrimes() {
        assertFalse(calculator.isPrime(0));
        assertFalse(calculator.isPrime(1));
        assertTrue(calculator.isPrime(2));
        assertTrue(calculator.isPrime(3));
        assertTrue(calculator.isPrime(13));
        assertFalse(calculator.isPrime(4));
        assertFalse(calculator.isPrime(9));
        assertFalse(calculator.isPrime(-7));
        assertTrue(calculator.isPrime(97));
    }
}
