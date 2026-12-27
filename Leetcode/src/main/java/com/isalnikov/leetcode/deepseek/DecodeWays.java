/**
 * LeetCode 91 — Decode Ways (Medium).
 * https://leetcode.com/problems/decode-ways/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class DecodeWays {

    /**
     * Задача: число способов декодировать строку цифр (1→A … 26→Z).
     *
     * Инсайт (rolling DP): dp[i] = (s[i-1]!='0' ? dp[i-1] : 0) +
     * (10<=s[i-2..i-1]<=26 && s[i-2]!='0' ? dp[i-2] : 0); храним только два
     * последних значения.
     *
     * Время O(n), память O(1).
     */
    public int numDecodings(String s) {
        int prev2 = 1, prev1 = 1;
        for (int i = 1; i <= s.length(); i++) {
            int cur = 0;
            if (s.charAt(i - 1) != '0') cur += prev1;
            if (i >= 2 && s.charAt(i - 2) != '0') {
                int two = (s.charAt(i - 2) - '0') * 10 + (s.charAt(i - 1) - '0');
                if (two >= 10 && two <= 26) cur += prev2;
            }
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}
