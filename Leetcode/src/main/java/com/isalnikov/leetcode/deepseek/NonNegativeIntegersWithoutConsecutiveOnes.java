/**
 * LeetCode 600 — Non-negative Integers without Consecutive Ones (Hard).
 * https://leetcode.com/problems/non-negative-integers-without-consecutive-ones/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute n=0..10000; n=10^9 → 2178309.
 *
 * ЧТО: число x из [0,n] без "11" в двоичной записи.
 *
 * ПОЧЕМУ: f[i] = валидные i-битные строки (Фибоначчи: f[0]=1, f[1]=2,
 * f[i]=f[i-1]+f[i-2]). Идём по битам n от старшего: если бит 1 — вариант
 * «0 здесь» даёт f[i] суффиксов; если перед этим тоже 1 (в n есть "11") —
 * стоп; иначе +1 за само n.
 *
 * МИНИ-ПРИМЕР n=5=101₂: i=2 бит 1 → res+=f[2]=3, prev=1; i=1 бит 0;
 *   i=0 бит 1 → res+=f[0]=1, prev=1; конец → res+1=5.
 *
 * Время O(1) (31 бит), память O(1).
 */
package com.isalnikov.leetcode.deepseek;

public class NonNegativeIntegersWithoutConsecutiveOnes {

    /**
     * Задача: количество чисел в [0,n] без подряд идущих единиц в двоичной записи.
     */
    public int findIntegers(int n) {
        int[] f = new int[31];
        f[0] = 1;
        f[1] = 2;
        for (int i = 2; i <= 30; i++) {
            f[i] = f[i - 1] + f[i - 2];
        }

        int res = 0;
        int prev = 0;

        for (int i = 30; i >= 0; i--) {
            int bit = (n >> i) & 1;
            if (bit == 1) {
                res += f[i];
                if (prev == 1) {
                    return res;
                }
            }
            prev = bit;
        }

        return res + 1;
    }
}
