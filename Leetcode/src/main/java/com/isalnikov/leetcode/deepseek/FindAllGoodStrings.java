/**
 * LeetCode 1397 — Find All Good Strings (Hard).
 * https://leetcode.com/problems/find-all-good-strings/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 51, 0, 2 + 6000 случайных тестов n<=3 против полного перебора.
 * (У qwen4 в автомате был неверный откат k-1 вместо pi[k-1].)
 *
 * ЧТО: число строк длины n в [s1,s2], не содержащих evil, mod 1e9+7.
 *
 * ПОЧЕМУ: KMP-автомат go[m][26] по evil (ns==m запрещён) + digit DP
 * countLE(bound) с флагом tight; ответ = countLE(s2)-countLE(s1)+
 * (s1 хорошая ? 1 : 0); O(n*m*26).
 *
 * МИНИ-ПРИМЕР: n=2 "aa".."da" evil="b" → 51 (79-28);
 * "gx".."gz" evil="x" → 2; "leetcode".."leetgoes" evil="leet" → 0.
 * Сложность: O(n*m*26) время, O(m*26) память.
 */
package com.isalnikov.leetcode.deepseek;

public class FindAllGoodStrings {

    static final long MOD = 1_000_000_007L;

    /**
     * KMP-автомат + digit DP по двум границам.
     */
    public int findGoodStrings(int n, String s1, String s2, String evil) {
        int m = evil.length();
        int[] pi = new int[m];
        for (int i = 1; i < m; i++) {
            int j = pi[i - 1];
            while (j > 0 && evil.charAt(i) != evil.charAt(j)) {
                j = pi[j - 1];
            }
            if (evil.charAt(i) == evil.charAt(j)) {
                j++;
            }
            pi[i] = j;
        }

        int[][] go = new int[m][26];
        for (int c = 0; c < 26; c++) {
            go[0][c] = (evil.charAt(0) - 'a' == c) ? 1 : 0;
        }
        for (int j = 1; j < m; j++) {
            for (int c = 0; c < 26; c++) {
                if (evil.charAt(j) - 'a' == c) {
                    go[j][c] = j + 1;
                } else {
                    go[j][c] = go[pi[j - 1]][c];
                }
            }
        }

        long cnt2 = countLE(n, s2, go, m);
        long cnt1 = countLE(n, s1, go, m);
        long ans = (cnt2 - cnt1 + (s1.contains(evil) ? 0 : 1)) % MOD;
        if (ans < 0) {
            ans += MOD;
        }
        return (int) ans;
    }

    private long countLE(int n, String bound, int[][] go, int m) {
        long[][] dp = new long[m][2];
        dp[0][1] = 1;
        for (int i = 0; i < n; i++) {
            long[][] ndp = new long[m][2];
            int b = bound.charAt(i) - 'a';
            for (int j = 0; j < m; j++) {
                for (int tight = 0; tight <= 1; tight++) {
                    long ways = dp[j][tight];
                    if (ways == 0) {
                        continue;
                    }
                    int limit = (tight == 1) ? b : 25;
                    for (int c = 0; c <= limit; c++) {
                        int ns = go[j][c];
                        if (ns == m) {
                            continue;
                        }
                        int nt = (tight == 1 && c == b) ? 1 : 0;
                        ndp[ns][nt] += ways;
                        if (ndp[ns][nt] >= MOD) {
                            ndp[ns][nt] -= MOD;
                        }
                    }
                }
            }
            dp = ndp;
        }
        long res = 0;
        for (int j = 0; j < m; j++) {
            res = (res + dp[j][0] + dp[j][1]) % MOD;
        }
        return res;
    }
}
