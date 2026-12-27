/**
 * LeetCode 87 — Scramble String (Hard).
 * https://leetcode.com/problems/scramble-string/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class ScrambleString {

    private final Map<String, Boolean> memo = new HashMap<>();

    /**
     * Задача: проверить, является ли s2 scrambled-строкой s1.
     *
     * Инсайт (рекурсия + мемоизация): на каждом разрезе k проверяем два варианта —
     * без обмена (s1[0,k)~s2[0,k) и s1[k,)~s2[k,)) и с обменом (скрещенное
     * сопоставление половин). Отсев по частотам букв убирает заведомо ложные ветки.
     *
     * Время ~O(n^4), память O(n^3).
     */
    public boolean isScramble(String s1, String s2) {
        if (s1.equals(s2)) return true;
        int n = s1.length();
        if (n != s2.length()) return false;
        String key = s1 + "#" + s2;
        Boolean cached = memo.get(key);
        if (cached != null) return cached;
        if (!sameCharCount(s1, s2)) { memo.put(key, false); return false; }
        for (int k = 1; k < n; k++) {
            if (isScramble(s1.substring(0, k), s2.substring(0, k))
                    && isScramble(s1.substring(k), s2.substring(k))) {
                memo.put(key, true); return true;
            }
            if (isScramble(s1.substring(0, k), s2.substring(n - k))
                    && isScramble(s1.substring(k), s2.substring(0, n - k))) {
                memo.put(key, true); return true;
            }
        }
        memo.put(key, false);
        return false;
    }

    private boolean sameCharCount(String s1, String s2) {
        int[] cnt = new int[26];
        for (int i = 0; i < s1.length(); i++) { cnt[s1.charAt(i) - 'a']++; cnt[s2.charAt(i) - 'a']--; }
        for (int c : cnt) if (c != 0) return false;
        return true;
    }
}
