package lab2;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @ParameterizedTest
    @CsvSource({"2,3,5", "-2,3,1", "0,0,0", "0.5,0.25,0.75"})
    void add(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({"5,3,2", "2,3,-1", "-2,-2,0", "1.5,0.25,1.25"})
    void subtract(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({"2,3,6", "-2,3,-6", "-2,-3,6", "0,5,0", "0.5,0.5,0.25"})
    void multiply(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({"6,3,2", "1,2,0.5", "-6,3,-2", "0,5,0"})
    void divide(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), 1e-10);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.0})
    void divideByZero(double b) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, b));
    }
}
