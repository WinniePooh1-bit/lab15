package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
