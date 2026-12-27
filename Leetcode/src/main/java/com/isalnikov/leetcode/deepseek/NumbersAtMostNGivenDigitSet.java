/**
 * LeetCode 902 — Numbers At Most N Given Digit Set (Hard).
 * https://leetcode.com/problems/numbers-at-most-n-given-digit-set/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 20, 29523, 1 + брутфорс n<=9999 на 7 наборах digits.
 *
 * ЧТО: digits — подмножество "1".."9" (без 0); n. Сколько положительных
 * чисел <= n состоят только из этих цифр (повторы разрешены)?
 *
 * ПОЧЕМУ: числа длины < L: сумма k^len (k = digits.length); длина L:
 * поразрядно по s = String.valueOf(n): цифры меньше s[i] дают
 * count * k^(L-1-i), равна — продолжаем, нет равной — break;
 * дошли до конца — +1 (само n). Итог <= n <= 1e9 (int).
 *
 * МИНИ-ПРИМЕР: ["1","3","5","7"], n=100: L=3, k=4: 4+16=20; длина 3:
 *   i=0 s='1': меньше нет, ==1 есть; i=1 s='0': меньше нет, ==0 нет → стоп
 *   → 20. ["7"], n=8: i=0 '8': '7'<'8' → +1*1^0=1; ==8 нет → 1.
 * Сложность: O(L*k) время, O(L) память.
 */
package com.isalnikov.leetcode.deepseek;

public class NumbersAtMostNGivenDigitSet {

    /**
     * Комбинаторный поразрядный подсчёт.
     */
    public int atMostNGivenDigitSet(String[] digits, int n) {
        int k = digits.length;
        String s = String.valueOf(n);
        int L = s.length();

        int[] pow = new int[L];
        pow[0] = 1;
        for (int i = 1; i < L; i++) {
            pow[i] = pow[i - 1] * k;
        }

        int answer = 0;
        for (int len = 1; len < L; len++) {
            answer += pow[len];
        }

        for (int i = 0; i < L; i++) {
            char cur = s.charAt(i);
            boolean hasEqual = false;

            for (String d : digits) {
                char dc = d.charAt(0);
                if (dc < cur) {
                    answer += pow[L - 1 - i];
                } else if (dc == cur) {
                    hasEqual = true;
                }
            }

            if (!hasEqual) {
                return answer;
            }
        }

        return answer + 1;
    }
}
