package com.example.primes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Execution(ExecutionMode.CONCURRENT)
class PrimeCounterTest {

    @BeforeEach
    void logThread(TestInfo testInfo) {
        System.out.printf("[%s] %s%n", Thread.currentThread().getName(), testInfo.getDisplayName());
    }

    @Test
    void testCountPrimesUpTo100() {
        assertEquals(25, PrimeCounter.countPrimes(100));
    }

    @Test
    void testFindPrimesUpTo100() {
        List<Integer> expected = List.of(
                2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
                31, 37, 41, 43, 47, 53, 59, 61, 67, 71,
                73, 79, 83, 89, 97
        );
        assertEquals(expected, PrimeCounter.findPrimes(100));
    }

    @Test
    void testIsPrimeForPrimeNumbers() {
        int[] primes = {2, 3, 5, 7, 11, 29, 53, 97};
        for (int prime : primes) {
            assertTrue(PrimeCounter.isPrime(prime), prime + " should be prime");
        }
    }

    @Test
    void testIsPrimeForNonPrimeNumbers() {
        int[] nonPrimes = {-7, 0, 1, 4, 9, 15, 25, 49, 100};
        for (int nonPrime : nonPrimes) {
            assertFalse(PrimeCounter.isPrime(nonPrime), nonPrime + " should not be prime");
        }
    }

    @Test
    void testCountAndFindPrimesBoundaryValues() {
        assertEquals(0, PrimeCounter.countPrimes(-10));
        assertEquals(0, PrimeCounter.countPrimes(0));
        assertEquals(0, PrimeCounter.countPrimes(1));
        assertEquals(List.of(), PrimeCounter.findPrimes(1));

        assertEquals(1, PrimeCounter.countPrimes(2));
        assertEquals(List.of(2), PrimeCounter.findPrimes(2));

        assertEquals(4, PrimeCounter.countPrimes(10));
        assertEquals(List.of(2, 3, 5, 7), PrimeCounter.findPrimes(10));
    }
}
