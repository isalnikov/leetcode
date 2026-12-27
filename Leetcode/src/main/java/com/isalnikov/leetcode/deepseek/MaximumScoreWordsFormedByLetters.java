/**
 * LeetCode 1255 — Maximum Score Words Formed by Letters (Hard).
 * https://leetcode.com/problems/maximum-score-words-formed-by-letters/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 23, 27, 0 + 5000 случайных тестов против перебора подмножеств.
 *
 * ЧТО: words[], letters[], score[26]; выбрать подмножество слов, не превысив
 * запас букв; максимизировать сумму очков использованных букв.
 *
 * ПОЧЕМУ: words <= 14 → перебор 2^14 подмножеств DFS с возвратом букв;
 * включаем слово, если хватает всех букв; берём максимум. O(2^n * L).
 *
 * МИНИ-ПРИМЕР: ["dog","cat","dad","good"], letters a,a,c,d,d,d,g,o,o,
 *   score a=1,c=9,d=5,g=3,o=2: "dad"+"good" = 1+15+3+4 = 23.
 * Сложность: O(2^n * L) время, O(n*26) память.
 */
package com.isalnikov.leetcode.deepseek;

public class MaximumScoreWordsFormedByLetters {

    /**
     * DFS с возвратом по словам.
     */
    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int[] avail = new int[26];
        for (char ch : letters) {
            avail[ch - 'a']++;
        }
        int n = words.length;
        int[][] cnt = new int[n][26];
        int[] wScore = new int[n];
        for (int i = 0; i < n; i++) {
            for (char ch : words[i].toCharArray()) {
                int idx = ch - 'a';
                cnt[i][idx]++;
                wScore[i] += score[idx];
            }
        }
        return dfs(0, cnt, wScore, avail);
    }

    private int dfs(int i, int[][] cnt, int[] wScore, int[] avail) {
        if (i == cnt.length) {
            return 0;
        }
        int best = dfs(i + 1, cnt, wScore, avail);

        boolean canTake = true;
        for (int j = 0; j < 26; j++) {
            if (cnt[i][j] > avail[j]) {
                canTake = false;
                break;
            }
        }
        if (canTake) {
            for (int j = 0; j < 26; j++) {
                avail[j] -= cnt[i][j];
            }
            best = Math.max(best, wScore[i] + dfs(i + 1, cnt, wScore, avail));
            for (int j = 0; j < 26; j++) {
                avail[j] += cnt[i][j];
            }
        }
        return best;
    }
}
