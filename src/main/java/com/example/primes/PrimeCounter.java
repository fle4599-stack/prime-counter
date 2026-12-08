package com.example.primes;

import java.util.ArrayList;
import java.util.List;

public class PrimeCounter {

    public static void main(String[] args) {
        int limit = 100;
        List<Integer> primes = findPrimes(limit);

        System.out.print("Простые числа от 1 до " + limit + ": ");
        for (int prime : primes) {
            System.out.print(prime + " ");
        }

        System.out.println("\nВсего простых чисел: " + primes.size());
    }

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static List<Integer> findPrimes(int limit) {
        List<Integer> primes = new ArrayList<>();
        for (int num = 1; num <= limit; num++) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }
        return primes;
    }

    public static int countPrimes(int limit) {
        int count = 0;
        for (int num = 1; num <= limit; num++) {
            if (isPrime(num)) {
                count++;
            }
        }
        return count;
    }
}
