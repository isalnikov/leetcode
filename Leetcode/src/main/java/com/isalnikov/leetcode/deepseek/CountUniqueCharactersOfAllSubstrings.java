/**
 * LeetCode 828 — Count Unique Characters of All Substrings of a Given String (Hard).
 * https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 10, 8, 92 + 5000 случайных строк против O(n^2)-брутфорса.
 *
 * ЧТО: сумма по всем подстрокам t числа символов, встречающихся в t ровно раз.
 *
 * ПОЧЕМУ: вклад s[i] уникален в [L,R] iff L ∈ (prev[i], i] и R ∈ [i, next[i]);
 * число таких подстрок = (i - prev[i]) * (next[i] - i). Сумма вкладов = ответ
 * (линейность; каждая пара «подстрока + уникальный символ» учтена один раз).
 *
 * КАК: prev прямым проходом (last[26]), next обратным (last[26]=n); long сумма.
 *
 * МИНИ-ПРИМЕР: "ABA": i=0 A: 1*2=2; i=1 B: 2*2=4; i=2 A: 2*1=2 → 8.
 *   "ABC": 1*3 + 2*2 + 3*1 = 10.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class CountUniqueCharactersOfAllSubstrings {

    /**
     * Сумма вкладов (i - prev[i]) * (next[i] - i) по всем позициям.
     */
    public int uniqueLetterString(String s) {
        int n = s.length();
        int[] prev = new int[n];
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'A';
            prev[i] = last[c];
            last[c] = i;
        }
        Arrays.fill(last, n);
        long answer = 0;
        for (int i = n - 1; i >= 0; i--) {
            int c = s.charAt(i) - 'A';
            int next = last[c];
            answer += 1L * (i - prev[i]) * (next - i);
            last[c] = i;
        }
        return (int) answer;
    }
}
