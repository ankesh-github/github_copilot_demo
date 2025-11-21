package com.ankesh.githubcopilot;

import java.math.BigInteger;

/**
 * Utilities for computing factorials.
 *
 * <p>This class uses {@link BigInteger} for factorials so callers can compute
 * large values without silent overflow. A convenience method returning a
 * {@code long} is provided and will throw {@link ArithmeticException} when the
 * value doesn't fit in a 64-bit signed long.</p>
 */
public class Factorial {

    /**
     * Program entry point.
     * Usage: java com.ankesh.githubcopilot.Factorial [n]
     * If no argument is provided, uses 5.
     */
    public static void main(String[] args) {
        int number = 5;
        if (args.length > 0) {
            try {
                number = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid number: " + args[0]);
                System.exit(2);
            }
        }

        // Handle negative input early with a friendly message
        if (number < 0) {
            System.err.println("Number must be non-negative: " + number);
            System.exit(2);
        }

        try {
            BigInteger fact = factorial(number);
            System.out.println(number + "! = " + fact);
            try {
                long asLong = factorialLong(number);
                System.out.println("As long: " + asLong);
            } catch (ArithmeticException ex) {
                System.out.println("Too large to represent as long.");
            }
        } catch (IllegalArgumentException ex) {
            System.err.println(ex.getMessage());
            System.exit(3);
        }
    }

    /**
     * Compute factorial of {@code n} using {@link BigInteger}.
     *
     * @param n non-negative integer
     * @return n! as {@link BigInteger}
     * @throws IllegalArgumentException when {@code n} is negative
     */
    public static BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    /**
     * Compute factorial and return the value as a {@code long}.
     *
     * @throws ArithmeticException when the factorial does not fit in a long
     */
    public static long factorialLong(int n) {
        BigInteger value = factorial(n);
        BigInteger max = BigInteger.valueOf(Long.MAX_VALUE);
        if (value.compareTo(max) > 0) {
            throw new ArithmeticException("Factorial result overflows a long");
        }
        return value.longValue();
    }
}



