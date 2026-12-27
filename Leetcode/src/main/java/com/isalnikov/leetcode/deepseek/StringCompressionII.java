/**
 * LeetCode 1531 — String Compression II (Hard).
 * https://leetcode.com/problems/string-compression-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 2, 3 + 6050 случайных тестов n<=10 против перебора подмножеств удалений.
 *
 * ЧТО: s n<=100, k удалений; минимум длины RLE (серия 1 → char; r>=2 →
 * char+digits(r); всё удалено → 0).
 *
 * ПОЧЕМУ: top-down DFS (i,k,prev,len): удалить s[i] или сохранить (при
 * совпадении серия растёт, +1 на 1→2, 9→10, 99→100; иначе новая серия +1);
 * мемоизация; O(n*k*27*n) состояний.
 *
 * МИНИ-ПРИМЕР: "aaabcccd", k=2 → удаляем 'b' и 'd' → "aaaccc" → "a3c3" = 4;
 * "aabbaa", k=2 → "aaaa" → "a4" = 2; "aaaaaaaaaaa", k=0 → "a11" = 3.
 * Сложность: O(n*k*27*n) время/память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class StringCompressionII {

    private int n;
    private char[] chars;
    private Map<Integer, Integer> memo;
    private static final int INF = 1_000_000_000;

    public int getLengthOfOptimalCompression(String s, int k) {
        n = s.length();
        chars = s.toCharArray();
        memo = new HashMap<>();
        return dfs(0, k, 26, 0);
    }

    private int dfs(int i, int k, int prev, int len) {
        if (i == n) return 0;
        if (k >= n - i) return 0;
        int key = (((i * 101 + k) * 27 + prev) * 101 + len);
        Integer cached = memo.get(key);
        if (cached != null) return cached;

        int best = INF;

        if (k > 0) {
            best = dfs(i + 1, k - 1, prev, len);
        }

        int cur = chars[i] - 'a';
        if (cur == prev) {
            int extra = (len == 1 || len == 9 || len == 99) ? 1 : 0;
            best = Math.min(best, extra + dfs(i + 1, k, prev, len + 1));
        } else {
            best = Math.min(best, 1 + dfs(i + 1, k, cur, 1));
        }

        memo.put(key, best);
        return best;
    }
}
