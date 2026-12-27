/**
 * LeetCode 564 — Find the Closest Palindrome (Hard).
 * https://leetcode.com/problems/find-the-closest-palindrome/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute-force n=1..100000 — 0 расхождений. B поправил: «11» → «9», а не «22».
 *
 * ЧТО: ближайший палиндром, строго отличный от n (tie → меньший), n до 18 цифр.
 *
 * ПОЧЕМУ: палиндром длины L задаётся первой половиной (k=(L+1)/2 цифр) →
 * проверяем зеркала half−1, half, half+1; для смены разрядности —
 * 10^(L−1)−1 (все 9-ки длины L−1) и 10^L+1. long достаточно (10^18+1 < 2^63).
 *
 * КАК: mirror(p, L) (если p ровно k цифр); отбрасываем == n; минимизируем
 * |cand−original|, при равенстве — меньший.
 *
 * МИНИ-ПРИМЕР "123": half=12 → 111,121,131; границы 99,1001 → 121.
 *   "10": half=1 → 0,11,22; 9,101 → tie 9 vs 11 → 9.
 */
package com.isalnikov.leetcode.deepseek;

public class FindTheClosestPalindrome {

    /**
     * Задача: ближайший палиндром к n (≠ n; tie → меньший).
     */
    public String nearestPalindromic(String n) {
        int len = n.length();
        int need = (len + 1) / 2;
        long half = Long.parseLong(n.substring(0, need));
        long original = Long.parseLong(n);

        long pow10 = 1;
        for (int i = 0; i < len; i++) pow10 *= 10;
        long shorter = pow10 / 10 - 1;
        long longer = pow10 + 1;

        long best = -1;
        long bestDiff = Long.MAX_VALUE;

        long[] prefixes = {half - 1, half, half + 1};
        for (long p : prefixes) {
            long cand = mirror(p, len);
            if (cand < 0 || cand == original) continue;
            long diff = Math.abs(cand - original);
            if (diff < bestDiff || (diff == bestDiff && (best < 0 || cand < best))) {
                best = cand;
                bestDiff = diff;
            }
        }

        for (long cand : new long[]{shorter, longer}) {
            if (cand == original) continue;
            long diff = Math.abs(cand - original);
            if (diff < bestDiff || (diff == bestDiff && (best < 0 || cand < best))) {
                best = cand;
                bestDiff = diff;
            }
        }
        return Long.toString(best);
    }

    private long mirror(long prefix, int len) {
        String s = Long.toString(prefix);
        int need = (len + 1) / 2;
        if (s.length() != need) return -1;
        StringBuilder sb = new StringBuilder(s);
        int start = (len % 2 == 0) ? s.length() - 1 : s.length() - 2;
        for (int i = start; i >= 0; i--) sb.append(s.charAt(i));
        return Long.parseLong(sb.toString());
    }
}
