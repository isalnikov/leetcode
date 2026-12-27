/**
 * LeetCode 940 — Distinct Subsequences II (Hard).
 * https://leetcode.com/problems/distinct-subsequences-ii/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 7, 6, 3 + 18 530 случайных/полных малых строк против брутфорса.
 *
 * ЧТО: число различных непустых подпоследовательностей строки s (как строк)
 * mod 1e9+7; len <= 2000.
 *
 * ПОЧЕМУ: dp[i] — число различных подпоследовательностей ВКЛЮЧАЯ пустую для
 * префикса длины i; dp[0]=1; добавление c: 2*dp[i-1] минус дубликаты,
 * порождённые прошлым вхождением c: dp[last[c]-1]; last[c]=i; ответ dp[n]-1.
 *
 * МИНИ-ПРИМЕР: "aba": dp 1→2→4→(8-1)=7 → ответ 6.
 *   "abc": 1→2→4→8 → 7.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class DistinctSubsequencesII {

    /**
     * DP по префиксам с вычитанием дубликатов по last[c].
     */
    public int distinctSubseqII(String s) {
        final int MOD = 1_000_000_007;
        int n = s.length();
        long[] dp = new long[n + 1];
        dp[0] = 1;
        int[] last = new int[26];
        for (int i = 1; i <= n; i++) {
            int c = s.charAt(i - 1) - 'a';
            long val = (2 * dp[i - 1] - (last[c] == 0 ? 0 : dp[last[c] - 1])) % MOD;
            dp[i] = ((val % MOD) + MOD) % MOD;
            last[c] = i;
        }
        return (int) ((dp[n] - 1 + MOD) % MOD);
    }
}
