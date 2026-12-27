/**
 * LeetCode 204 — Count Primes (Medium).
 * https://leetcode.com/problems/count-primes/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class CountPrimes {

    /**
     * Задача: число простых чисел, строго меньших n.
     *
     * Инсайт (решето Эратосфена): составное x имеет делитель <= sqrt(x);
     * вычёркиваем кратные от i*i; i только до sqrt(n).
     *
     * Время O(n log log n), память O(n).
     */
    public int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] composite = new boolean[n];
        int limit = (int) Math.sqrt(n);
        for (int i = 2; i <= limit; i++) {
            if (!composite[i]) {
                for (int j = i * i; j < n; j += i) composite[j] = true;
            }
        }
        int count = 0;
        for (int i = 2; i < n; i++) if (!composite[i]) count++;
        return count;
    }
}
