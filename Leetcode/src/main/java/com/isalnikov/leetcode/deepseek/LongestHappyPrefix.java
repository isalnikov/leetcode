/**
 * LeetCode 1392 — Longest Happy Prefix (Hard).
 * https://leetcode.com/problems/longest-happy-prefix/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры l, abab, leet, "" + 12 500 случайных строк n<=30 против брутфорса.
 *
 * ЧТО: самый длинный непустой собственный префикс, являющийся суффиксом.
 *
 * ПОЧЕМУ: KMP pi[i] — длина наибольшей собственной границы s[0..i]; откат
 * j=pi[j-1]; ответ s.substring(0, pi[n-1]); O(n).
 *
 * МИНИ-ПРИМЕР: "ababab" pi=[0,0,1,2,3,4] → "abab"; "level" → "l";
 * "leetcodeleet" → "leet"; "a" → "".
 * Сложность: O(n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

public class LongestHappyPrefix {

    /**
     * KMP prefix function.
     */
    public String longestPrefix(String s) {
        int n = s.length();
        int[] pi = new int[n];
        for (int i = 1; i < n; i++) {
            int j = pi[i - 1];
            while (j > 0 && s.charAt(i) != s.charAt(j)) {
                j = pi[j - 1];
            }
            if (s.charAt(i) == s.charAt(j)) {
                j++;
            }
            pi[i] = j;
        }
        return s.substring(0, pi[n - 1]);
    }
}
