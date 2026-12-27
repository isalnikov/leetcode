/**
 * LeetCode 264 — Ugly Number II (Medium).
 * https://leetcode.com/problems/ugly-number-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class UglyNumberII {

    /**
     * Задача: n-е уродливое число (простые делители только 2, 3, 5; 1-е — это 1).
     *
     * Инсайт (DP три указателя): следующий = min(ugly[p2]*2, ugly[p3]*3, ugly[p5]*5);
     * продвигаем совпавшие указатели (убирает дубли).
     *
     * Время O(n), память O(n).
     */
    public int nthUglyNumber(int n) {
        int[] ugly = new int[n];
        ugly[0] = 1;
        int p2 = 0, p3 = 0, p5 = 0;
        for (int i = 1; i < n; i++) {
            int a = ugly[p2] * 2, b = ugly[p3] * 3, c = ugly[p5] * 5;
            ugly[i] = Math.min(a, Math.min(b, c));
            if (ugly[i] == a) p2++;
            if (ugly[i] == b) p3++;
            if (ugly[i] == c) p5++;
        }
        return ugly[n - 1];
    }
}
