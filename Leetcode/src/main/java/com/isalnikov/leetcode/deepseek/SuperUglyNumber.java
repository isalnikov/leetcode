/**
 * LeetCode 313 — Super Ugly Number (Medium).
 * https://leetcode.com/problems/super-ugly-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SuperUglyNumber {

    /**
     * Задача: n-е супер-уродливое число (простые делители из primes; 1-е = 1).
     *
     * Инсайт (k-указателей): cand[j]=ugly[idx[j]]*primes[j]; минимум → следующее;
     * сдвигаем все указатели с этим минимумом. long от переполнения.
     *
     * Время O(n*k), память O(n+k).
     */
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;
        long[] ugly = new long[n];
        ugly[0] = 1L;
        int[] idx = new int[k];
        long[] cand = new long[k];
        for (int j = 0; j < k; j++) cand[j] = primes[j];
        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;
            for (int j = 0; j < k; j++) if (cand[j] < next) next = cand[j];
            ugly[i] = next;
            for (int j = 0; j < k; j++) if (cand[j] == next) { idx[j]++; cand[j] = ugly[idx[j]] * primes[j]; }
        }
        return (int) ugly[n - 1];
    }
}
