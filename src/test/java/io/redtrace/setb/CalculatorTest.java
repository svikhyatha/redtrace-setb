package io.redtrace.setb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void addsPositiveNumbers() {
        assertEquals(5, Calculator.add(2, 3));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(12, Calculator.multiply(3, 4));
    }

    @Test
    void clampsToRange() {
        assertEquals(10, Calculator.clamp(15, 0, 10));
        assertEquals(0, Calculator.clamp(-4, 0, 10));
        assertEquals(7, Calculator.clamp(7, 0, 10));
    }

    @Test
    void rejectsReversedRange() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.clamp(1, 5, 2));
    }
}
