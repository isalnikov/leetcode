/**
 * LeetCode 5 — Longest Palindromic Substring (Medium).
 * https://leetcode.com/problems/longest-palindromic-substring/
 * Accepted (Java), 0 ms.
 *
 * Решение построено двумя моделями (qwen4-multilingual и local-deepseek-v4.1-flash),
 * выбрано как наиболее эффективное арбитром GhostLine.
 */
package com.isalnikov.leetcode.deepseek;

public class LongestPalindromicSubstring {

    /**
     * Задача: вернуть самую длинную подстроку-палиндром в строке s.
     *
     * Идея — алгоритм Манакера (Manacher), O(n):
     *  1) между символами (и по краям) вставляем разделители '#', а также '^' и '$'
     *     как «стенки», чтобы чётные и нечётные палиндромы обрабатывались одинаково;
     *  2) идём по центрам i и храним самый правый достигнутый край палиндрома (right)
     *     и его центр (center). Если i внутри уже известного палиндрома, начальный
     *     радиус p[i] берём зеркально (p[2*center - i]) — переиспользуем знание;
     *  3) затем расширяем палиндром сравнением символов слева/справа;
     *  4) переводим лучший центр и радиус обратно в индексы исходной строки.
     *
     * Инсайт: зеркальный перенос радиуса внутри правой границы даёт линейное время
     * вместо квадратичного «расширения из центра».
     *
     * Время O(n), память O(n) (на преобразованную строку и массив радиусов).
     * Не подсматривал — стандартный алгоритм, воспроизведён по памяти.
     */
    public String longestPalindrome(String s) {
        StringBuilder t = new StringBuilder("^#");
        for (char c : s.toCharArray()) t.append(c).append('#');
        t.append('$');

        int n = t.length();
        int[] p = new int[n];              // p[i] — радиус палиндрома с центром i
        int center = 0, right = 0;         // граница самого правого палиндрома
        int bestLen = 0, bestCenter = 0;

        for (int i = 1; i < n - 1; i++) {
            if (i < right) p[i] = Math.min(right - i, p[2 * center - i]);
            while (t.charAt(i + p[i] + 1) == t.charAt(i - p[i] - 1)) p[i]++;
            if (i + p[i] > right) { center = i; right = i + p[i]; }
            if (p[i] > bestLen) { bestLen = p[i]; bestCenter = i; }
        }

        int start = (bestCenter - bestLen) / 2;
        return s.substring(start, start + bestLen);
    }
}
