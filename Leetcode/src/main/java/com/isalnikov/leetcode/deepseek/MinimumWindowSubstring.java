/**
 * LeetCode 76 — Minimum Window Substring (Hard).
 * https://leetcode.com/problems/minimum-window-substring/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumWindowSubstring {

    /**
     * Задача: минимальное окно в s, содержащее все символы t с учётом кратностей.
     *
     * Инсайт (скользящее окно): need[128] + required/formed; расширяем right (расходуя
     * need), при formed == required сжимаем left, запоминая минимальное окно.
     *
     * Время O(|s|+|t|), память O(1).
     */
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int required = 0;
        for (int v : need) if (v > 0) required++;
        int formed = 0, left = 0, bestLen = Integer.MAX_VALUE, bestLeft = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            need[c]--;
            if (need[c] == 0) formed++;
            while (formed == required) {
                if (right - left + 1 < bestLen) { bestLen = right - left + 1; bestLeft = left; }
                char l = s.charAt(left);
                need[l]++;
                if (need[l] > 0) formed--;
                left++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + bestLen);
    }
}
