/**
 * LeetCode 878 — Nth Magical Number (Hard).
 * https://leetcode.com/problems/nth-magical-number/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 2, 6, 10, 8 + 2000 случайных тестов против перебора.
 *
 * ЧТО: магическое число делится на a или b; вернуть n-е магическое число
 * по модулю 1e9+7 (n<=1e9, a,b<=4e4).
 *
 * ПОЧЕМУ: count(x) = x/a + x/b - x/lcm(a,b) — сколько магических <= x
 * (включение-исключение). Монотонна; n-е магическое = минимальное x с
 * count(x) >= n. Бинарный поиск в [0, min(a,b)*n] (до 4e13 — long).
 *
 * МИНИ-ПРИМЕР: n=4, a=2, b=3: магические 2,3,4,6 → count(5)=3<4,
 *   count(6)=4 → 6. n=5, a=2, b=4: магические 2,4,6,8,10 → 10.
 * Сложность: O(log(min(a,b)*n)) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class NthMagicalNumber {

    /**
     * Бинарный поиск с функцией count(x) через LCM.
     */
    public int nthMagicalNumber(int n, int a, int b) {
        final long MOD = 1_000_000_007L;

        long g = gcd(a, b);
        long lcm = (long) a / g * b;

        long lo = 0, hi = (long) Math.min(a, b) * n;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long count = mid / a + mid / b - mid / lcm;
            if (count >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) (lo % MOD);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }
}
