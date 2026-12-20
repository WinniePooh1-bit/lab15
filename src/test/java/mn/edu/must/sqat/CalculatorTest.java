package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void addPositiveNumbers() {
        assertEquals(9, calculator.add(4, 5));
    }

    @Test
    void addNegativeNumbers() {
        assertEquals(-9, calculator.add(-4, -5));
    }

    @Test
    void subtractPositiveNumbers() {
        assertEquals(3, calculator.subtract(8, 5));
    }

    @Test
    void subtractNegativeNumbers() {
        assertEquals(-3, calculator.subtract(-8, -5));
    }

    @Test
    void multiplyPositiveNumbers() {
        assertEquals(20, calculator.multiply(4, 5));
    }

    @Test
    void multiplyByZero() {
        assertEquals(0, calculator.multiply(-8, 0));
    }

    @Test
    void multiplyNegativeNumbers() {
        assertEquals(-20, calculator.multiply(-4, 5));
    }

    @Test
    void multiplyTwoNegativeNumbers() {
        assertEquals(20, calculator.multiply(-4, -5));
    }

    @Test
    void divideEvenly() {
        assertEquals(4.0, calculator.divide(8, 2));
    }

    @Test
    void divideNegativeByPositive() {
        assertEquals(-3.5, calculator.divide(-7, 2));
    }

    @Test
    void divideRepeatingDecimal() {
        assertEquals(1.0 / 3.0, calculator.divide(1, 3), 0.000001);
    }

    @Test
    void divideZeroDividend() {
        assertEquals(0.0, calculator.divide(0, 5));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void percentOfNormalValues() {
        assertEquals(25.0, calculator.percentOf(50, 200));
    }

    @Test
    void percentOfNegativeValues() {
        assertEquals(-25.0, calculator.percentOf(-50, 200));
    }

    @Test
    void percentOfZeroReferenceReturnsZero() {
        assertEquals(0.0, calculator.percentOf(25, 0));
    }
}
