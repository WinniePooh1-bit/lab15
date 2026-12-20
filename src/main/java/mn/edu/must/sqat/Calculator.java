package mn.edu.must.sqat;

/**
 * Basic calculator used for the Lab 15 workflow exercise.
 */
public class Calculator {

    /**
     * Adds two integers.
     *
     * @param a first value
     * @param b second value
     * @return the sum of the values
     */
    public int add(final int a, final int b) {
        return a + b;
    }

    /**
     * Subtracts the second integer from the first.
     *
     * @param a first value
     * @param b value to subtract
     * @return the difference between the values
     */
    public int subtract(final int a, final int b) {
        return a - b;
    }

    /**
     * Multiplies two integers.
     *
     * @param a first value
     * @param b second value
     * @return the product of the values
     */
    public int multiply(final int a, final int b) {
        return a * b;
    }

    /**
     * Divides the first value by the second value.
     *
     * @param a dividend
     * @param b divisor
     * @return the quotient, including fractional values
     * @throws IllegalArgumentException when the divisor is zero
     */
    public double divide(final int a, final int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor must not be zero.");
        }
        return (double) a / b;
    }
    /**
     * Calculates what percentage the first value is of the second value.
     *
     * @param a value to convert to a percentage
     * @param b reference value
     * @return percentage value, or zero when the reference value is zero
     */
    public double percentOf(final int a, final int b) {
        if (b == 0) {
            return 0.0;
        }
        return a * 100.0 / b;
    }
}
