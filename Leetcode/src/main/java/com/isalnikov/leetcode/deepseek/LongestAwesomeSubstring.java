/**
 * LeetCode 1542 — Find Longest Awesome Substring (Hard).
 * https://leetcode.com/problems/find-longest-awesome-substring/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 5, 1, 6 + 5000 случайных тестов n<=200 против O(n^2) брутфорса.
 *
 * ЧТО: строка цифр n<=1e5; максимальная длина подстроки, переставляемой
 * в палиндром.
 *
 * ПОЧЕМУ: <=1 нечётной цифры; маска чётности префикса; first[1024]; проверяем
 * mask и mask^(1<<d); O(10n).
 *
 * МИНИ-ПРИМЕР: "3242415" → 5 ("24241" → "24142"); "12345678" → 1;
 * "213123" → 6.
 * Сложность: O(10n) время, O(1024) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class LongestAwesomeSubstring {

    /**
     * Префиксные маски чётности 10 цифр.
     */
    public int longestAwesome(String s) {
        int[] first = new int[1024];
        Arrays.fill(first, -1);
        first[0] = 0;
        int mask = 0;
        int best = 0;
        for (int i = 1; i <= s.length(); i++) {
            mask ^= 1 << (s.charAt(i - 1) - '0');
            if (first[mask] != -1) {
                best = Math.max(best, i - first[mask]);
            }
            for (int d = 0; d < 10; d++) {
                int target = mask ^ (1 << d);
                if (first[target] != -1) {
                    best = Math.max(best, i - first[target]);
                }
            }
            if (first[mask] == -1) {
                first[mask] = i;
            }
        }
        return best;
    }
}
