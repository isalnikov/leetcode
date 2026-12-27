/**
 * LeetCode 639 — Decode Ways II (Hard).
 * https://leetcode.com/problems/decode-ways-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute 2000+ случайных строк (раскрытие '*' в 1..9) — 0 расхождений;
 * len 100000 — ~6 мс.
 *
 * ЧТО: число декодирований строки (цифры + '*'; '*' = 1..9; буквы A-Z = 1..26),
 * mod 1e9+7.
 *
 * ПОЧЕМУ: dp по длине префикса (последний символ — одиночное число или пара).
 * Для '*': одиночный = 9; '*b' b∈0..6 → 2, b∈7..9 → 1; 'a*' a=1 → 9,
 * a=2 → 6; '**' → 15; цифры 10..26 → 1.
 *
 * КАК: dp[i] = вклад одиночного b к dp[i-1] + вклад пары (a,b) к dp[i-2];
 * long-произведения, mod.
 *
 * МИНИ-ПРИМЕР: "*" → 9; "1*" → 9+9 = 18; "2*" → 9+6 = 15.
 *   "***" → 999; "**" → 96; "*1" → 11.
 *
 * Время O(n), память O(1).
 */
package com.isalnikov.leetcode.deepseek;

public class DecodeWaysII {

    private static final int MOD = 1_000_000_007;

    /**
     * Задача: число способов декодирования строки с '*' (mod 1e9+7).
     */
    public int numDecodings(String s) {
        int n = s.length();
        long dp0 = 1;
        long dp1 = singleWays(s.charAt(0));
        if (n == 1) {
            return (int) dp1;
        }
        for (int i = 2; i <= n; ++i) {
            char a = s.charAt(i - 2);
            char b = s.charAt(i - 1);
            long cur = (b == '*') ? 9L * dp1 : (b == '0' ? 0L : dp1);
            cur += (long) pairWays(a, b) * dp0;
            cur %= MOD;
            dp0 = dp1;
            dp1 = cur;
        }
        return (int) dp1;
    }

    private int singleWays(char c) {
        if (c == '*') return 9;
        return c == '0' ? 0 : 1;
    }

    private int pairWays(char a, char b) {
        if (a == '*' && b == '*') return 15;
        if (a == '*') return b <= '6' ? 2 : 1;
        if (b == '*') {
            if (a == '1') return 9;
            return a == '2' ? 6 : 0;
        }
        int value = (a - '0') * 10 + (b - '0');
        return (value >= 10 && value <= 26) ? 1 : 0;
    }
}
