/**
 * LeetCode 233 — Number of Digit One (Hard).
 * https://leetcode.com/problems/number-of-digit-one/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class NumberOfDigitOne {

    /**
     * Задача: сколько раз цифра 1 встречается во всех числах <= n.
     *
     * Инсайт (поразрядный подсчёт): для степени 10 i: (n/i+8)/10*i + (цифра==1 ? n%i+1 : 0).
     *
     * Время O(log n), память O(1).
     */
    public int countDigitOne(int n) {
        long count = 0;
        for (long i = 1; i <= n; i *= 10) {
            count += (n / i + 8) / 10 * i;
            if (n / i % 10 == 1) count += n % i + 1;
        }
        return (int) count;
    }
}
