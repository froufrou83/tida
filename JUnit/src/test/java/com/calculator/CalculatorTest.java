package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testSum() {
        double result = calculator.sum(5.0, 3.0);
        assertEquals(8.0, result, 0.001);
        assertEquals(8.0, calculator.getResult(), 0.001);
    }

    @Test
    public void testSubtract() {
        double result = calculator.subtract(10.0, 4.0);
        assertEquals(6.0, result, 0.001);
        assertEquals(6.0, calculator.getResult(), 0.001);
    }

    @Test
    public void testMultiply() {
        double result = calculator.multiply(6.0, 7.0);
        assertEquals(42.0, result, 0.001);
        assertEquals(42.0, calculator.getResult(), 0.001);
    }

    @Test
    public void testDivide() {
        double result = calculator.divide(20.0, 4.0);
        assertEquals(5.0, result, 0.001);
        assertEquals(5.0, calculator.getResult(), 0.001);
    }

    @Test
    public void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10.0, 0.0);
        });
    }

    @Test
    public void testHistory() {
        calculator.sum(5.0, 3.0);
        calculator.subtract(10.0, 2.0);
        calculator.multiply(4.0, 5.0);
        
        String history = calculator.displayHistory();
        assertNotNull(history);
        assertTrue(history.contains("sum"));
        assertTrue(history.contains("subtract"));
        assertTrue(history.contains("multiply"));
    }

    @Test
    public void testEmptyHistory() {
        String history = calculator.displayHistory();
        assertEquals("No history available", history);
    }

    @Test
    public void testClearHistory() {
        calculator.sum(5.0, 3.0);
        calculator.clearHistory();
        String history = calculator.displayHistory();
        assertEquals("No history available", history);
    }

    @Test
    public void testMultipleOperations() {
        calculator.sum(10.0, 5.0);
        assertEquals(15.0, calculator.getResult(), 0.001);
        
        calculator.multiply(3.0, 4.0);
        assertEquals(12.0, calculator.getResult(), 0.001);
        
        calculator.divide(100.0, 10.0);
        assertEquals(10.0, calculator.getResult(), 0.001);
    }
}
