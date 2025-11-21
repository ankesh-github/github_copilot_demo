package com.ankesh.githubcopilot;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {

    @Test
    void factorialOfZeroIsOne() {
        assertEquals(BigInteger.ONE, Factorial.factorial(0));
    }

    @Test
    void factorialOfSmallNumber() {
        assertEquals(BigInteger.valueOf(120), Factorial.factorial(5));
    }

    @Test
    void negativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
    }

    @Test
    void factorialLongOverflow() {
        // 21! is larger than Long.MAX_VALUE (20! fits in long)
        assertThrows(ArithmeticException.class, () -> Factorial.factorialLong(21));
        assertEquals(2432902008176640000L, Factorial.factorialLong(20));
    }
}
