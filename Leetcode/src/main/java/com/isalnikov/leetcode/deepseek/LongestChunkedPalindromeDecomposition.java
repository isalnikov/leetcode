/**
 * LeetCode 1147 — Longest Chunked Palindrome Decomposition (Hard).
 * https://leetcode.com/problems/longest-chunked-palindrome-decomposition/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 7, 1, 11 + 20 000 случайных строк против перебора 2^(n-1) разбиений.
 *
 * ЧТО: разбить text (n<=1000) на максимальное k непустых кусков, чтобы
 * chunk[i] == chunk[k-1-i] (палиндромная последовательность кусков).
 *
 * ПОЧЕМУ: жадно берём самый короткий префикс, равный суффиксу той же длины;
 * отрезав пару, внутри та же задача; короткий внешний кусок не уменьшает число
 * кусков (обменный аргумент). Нет совпадения — остаток один кусок.
 *
 * МИНИ-ПРИМЕР: "ghiabcdefhelloadamhelloabcdefghi": "ghi"(2) → "abcdef"(4) →
 *   "hello"(6) → остаток "adam" +1 → 7. "merchant" → 1.
 * Сложность: O(n^2) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class LongestChunkedPalindromeDecomposition {

    /**
     * Жадные два указателя: минимальный совпадающий префикс/суффикс.
     */
    public int longestDecomposition(String text) {
        int n = text.length();
        int l = 0, r = n - 1;
        int count = 0;
        while (l <= r) {
            int lenMax = (r - l + 1) / 2;
            boolean found = false;
            for (int k = 1; k <= lenMax; k++) {
                boolean eq = true;
                for (int t = 0; t < k; t++) {
                    if (text.charAt(l + t) != text.charAt(r - k + 1 + t)) {
                        eq = false;
                        break;
                    }
                }
                if (eq) {
                    count += 2;
                    l += k;
                    r -= k;
                    found = true;
                    break;
                }
            }
            if (!found) {
                count += 1;
                break;
            }
        }
        return count;
    }
}
