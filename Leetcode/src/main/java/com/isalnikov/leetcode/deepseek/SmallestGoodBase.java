/**
 * LeetCode 483 — Smallest Good Base (Hard).
 * https://leetcode.com/problems/smallest-good-base/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute-force n=3..1000 + 20000 random ≤10^12 — OK; 0.87 мс на 10^18.
 *
 * ЧТО: n (3..10^18) → наименьшее основание b, в котором n = 1 + b + ... + b^k.
 *
 * ПОЧЕМУ: меньше b — больше цифр (k+1) → перебираем k от maxK=floor(log2 n) вниз;
 * первое найденное b минимально. Для фиксированного k полином строго растёт
 * по b → бинарный поиск на [2, sqrt(n)]; k=1 всегда даёт b=n-1. BigInteger —
 * от переполнения (ранний выход при сумме > n).
 *
 * КАК: comparePoly(mid,k,num); если 0 → return b; иначе lo++/hi--.
 *
 * МИНИ-ПРИМЕР n=13: maxK=3; k=3: b=2 → 15≠13; k=2: b=3 → 13 ✓ → "3".
 *   n=4681 → b=8 (1+8+64+512+4096 = 4681).
 *
 * Время O(log² n · log n) (BigInteger-полином), память O(1).
 */
package com.isalnikov.leetcode.deepseek;

import java.math.BigInteger;

public class SmallestGoodBase {

    /**
     * Задача: наименьшее основание b, в котором n — «111…1».
     */
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);
        int maxK = 63 - Long.numberOfLeadingZeros(num);
        long upper = floorSqrt(num);

        for (int k = maxK; k >= 2; k--) {
            long lo = 2, hi = upper;
            while (lo <= hi) {
                long mid = lo + (hi - lo) / 2;
                int cmp = comparePoly(mid, k, num);
                if (cmp == 0) {
                    return String.valueOf(mid);
                } else if (cmp < 0) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }

        return String.valueOf(num - 1);
    }

    private long floorSqrt(long x) {
        long r = (long) Math.sqrt(x);
        while ((r + 1) <= x / (r + 1)) r++;
        while (r > x / r) r--;
        return r;
    }

    private int comparePoly(long b, int k, long target) {
        BigInteger base = BigInteger.valueOf(b);
        BigInteger limit = BigInteger.valueOf(target);
        BigInteger sum = BigInteger.ONE;

        for (int i = 0; i < k; i++) {
            sum = sum.multiply(base).add(BigInteger.ONE);
            if (sum.compareTo(limit) > 0) {
                return 1;
            }
        }
        return sum.compareTo(limit);
    }
}
