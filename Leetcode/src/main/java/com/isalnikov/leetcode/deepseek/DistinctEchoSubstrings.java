/**
 * LeetCode 1316 — Distinct Echo Substrings (Hard).
 * https://leetcode.com/problems/distinct-echo-substrings/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 2 + 16 000 случайных строк n<=16 против brute-force Set<String>.
 *
 * ЧТО: число различных непустых подстрок вида t+t (n<=2000).
 *
 * ПОЧЕМУ: перебор начала i и половины len; равенство половин за O(1) двойным
 * rolling hash (mod 1e9+7, 1e9+9); ключ (h1,h2) полной подстроки в HashSet;
 * O(n^2).
 *
 * МИНИ-ПРИМЕР: "abcabcabc" → 3 ("abcabc","bcabca","cabcab"); "aaaaa" → 2.
 * Сложность: O(n^2) время, O(n^2) память (Set).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.Set;

public class DistinctEchoSubstrings {

    private static final long MOD1 = 1_000_000_007L;
    private static final long MOD2 = 1_000_000_009L;
    private static final long BASE = 911_382_323L;

    /**
     * Двойной rolling hash + множество ключей эхо-подстрок.
     */
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        long[] pref1 = new long[n + 1];
        long[] pref2 = new long[n + 1];
        long[] pow1 = new long[n + 1];
        long[] pow2 = new long[n + 1];
        pow1[0] = 1;
        pow2[0] = 1;

        for (int i = 0; i < n; i++) {
            long c = text.charAt(i) - 'a' + 1;
            pref1[i + 1] = (pref1[i] * BASE + c) % MOD1;
            pref2[i + 1] = (pref2[i] * BASE + c) % MOD2;
            pow1[i + 1] = (pow1[i] * BASE) % MOD1;
            pow2[i + 1] = (pow2[i] * BASE) % MOD2;
        }

        Set<Long> seen = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int len = 1; i + 2 * len <= n; len++) {
                long h1Left = getHash(pref1, pow1, MOD1, i, i + len);
                long h1Right = getHash(pref1, pow1, MOD1, i + len, i + 2 * len);
                if (h1Left != h1Right) {
                    continue;
                }

                long h2Left = getHash(pref2, pow2, MOD2, i, i + len);
                long h2Right = getHash(pref2, pow2, MOD2, i + len, i + 2 * len);
                if (h2Left != h2Right) {
                    continue;
                }

                long full1 = getHash(pref1, pow1, MOD1, i, i + 2 * len);
                long full2 = getHash(pref2, pow2, MOD2, i, i + 2 * len);
                seen.add((full1 << 32) | full2);
            }
        }

        return seen.size();
    }

    private long getHash(long[] pref, long[] pow, long mod, int l, int r) {
        return (pref[r] - pref[l] * pow[r - l] % mod + mod) % mod;
    }
}
