/**
 * LeetCode 1163 — Last Substring in Lexicographical Order (Hard).
 * https://leetcode.com/problems/last-substring-in-lexicographical-order/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры "bab", "tcode" + 20 000 случайных строк против перебора суффиксов,
 * стресс n=400000 (~1 мс).
 *
 * ЧТО: вернуть лексикографически наибольшую подстроку s (n<=4e5).
 *
 * ПОЧЕМУ: максимальная подстрока — всегда суффикс (подстрока = префикс
 * суффикса, префикс короче → меньше). Два указателя i (лучший), j (challenger),
 * k (совпавший префикс): равны → k++; s[i+k]<s[j+k] → i=max(i+k+1,j), j=i+1,
 * k=0; иначе j=j+k+1, k=0. Каждый сдвиг сжигает >=1 позицию → O(n).
 *
 * МИНИ-ПРИМЕР: "abab" → i=1 → "bab"; "leetcode" → i=3 → "tcode".
 * Сложность: O(n) время, O(1) доп. память.
 */
package com.isalnikov.leetcode.deepseek;

public class LastSubstringInLexicographicalOrder {

    /**
     * Два указателя с амортизированно O(n) сравнением суффиксов.
     */
    public String lastSubstring(String s) {
        int n = s.length();
        int i = 0, j = 1, k = 0;
        while (j + k < n) {
            if (s.charAt(i + k) == s.charAt(j + k)) {
                k++;
            } else if (s.charAt(i + k) < s.charAt(j + k)) {
                i = Math.max(i + k + 1, j);
                j = i + 1;
                k = 0;
            } else {
                j = j + k + 1;
                k = 0;
            }
        }
        return s.substring(i);
    }
}
