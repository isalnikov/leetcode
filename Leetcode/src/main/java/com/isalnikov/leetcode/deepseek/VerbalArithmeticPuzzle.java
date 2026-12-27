/**
 * LeetCode 1307 — Verbal Arithmetic Puzzle (Hard).
 * https://leetcode.com/problems/verbal-arithmetic-puzzle/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры SEND+MORE=MONEY, SIX+SEVEN+SEVEN=TWENTY, LEET+CODE=POINT + 250
 * случайных головоломок против полного перебора перестановок.
 *
 * ЧТО: sum(words)==result при инъективном отображении букв в цифры 0..9,
 * без ведущих нулей (для чисел длины > 1); букв <= 10.
 *
 * ПОЧЕМУ: столбиковый DFS справа налево с переносом carry; на разряде
 * (sum(цифр слов) + carry - цифра результата) % 10 == 0, nextCarry = diff/10;
 * назначаем только буквы текущего столбца, отсекая сразу; в конце carry==0.
 *
 * МИНИ-ПРИМЕР: "SEND"+"MORE"="MONEY" → true (9567+1085=10652);
 *   "LEET"+"CODE"="POINT" → false.
 * Сложность: O(10! * L) худший случай, память O(L*26).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class VerbalArithmeticPuzzle {

    private int[] digit;
    private boolean[] leading;
    private int used;
    private int maxLen;
    private int[] resLetter;
    private int[][] colLetters;
    private int[][] colCounts;

    /**
     * Столбиковый DFS с переносом и перебором цифр по буквам столбца.
     */
    public boolean isSolvable(String[] words, String result) {
        digit = new int[26];
        Arrays.fill(digit, -1);
        leading = new boolean[26];
        used = 0;

        int maxWordLen = 0;
        boolean[] seen = new boolean[26];
        int unique = 0;
        for (String w : words) {
            maxWordLen = Math.max(maxWordLen, w.length());
            if (w.length() > 1) leading[w.charAt(0) - 'A'] = true;
            for (int i = 0; i < w.length(); i++) {
                int c = w.charAt(i) - 'A';
                if (!seen[c]) {
                    seen[c] = true;
                    unique++;
                }
            }
        }

        if (result.length() > 1) leading[result.charAt(0) - 'A'] = true;
        for (int i = 0; i < result.length(); i++) {
            int c = result.charAt(i) - 'A';
            if (!seen[c]) {
                seen[c] = true;
                unique++;
            }
        }

        if (unique > 10) return false;
        if (maxWordLen > result.length()) return false;

        maxLen = Math.max(maxWordLen, result.length());
        int[][] count = new int[maxLen][26];
        resLetter = new int[maxLen];
        Arrays.fill(resLetter, -1);

        for (int col = 0; col < maxLen; col++) {
            for (String w : words) {
                int idx = w.length() - 1 - col;
                if (idx >= 0) count[col][w.charAt(idx) - 'A']++;
            }
            int ridx = result.length() - 1 - col;
            if (ridx >= 0) resLetter[col] = result.charAt(ridx) - 'A';
        }

        colLetters = new int[maxLen][];
        colCounts = new int[maxLen][];
        for (int col = 0; col < maxLen; col++) {
            int len = 0;
            for (int c = 0; c < 26; c++) {
                if (count[col][c] > 0) len++;
            }
            if (resLetter[col] != -1 && count[col][resLetter[col]] == 0) len++;

            int[] letters = new int[len];
            int[] counts = new int[len];
            int p = 0;
            for (int c = 0; c < 26; c++) {
                if (count[col][c] > 0) {
                    letters[p] = c;
                    counts[p] = count[col][c];
                    p++;
                }
            }
            if (resLetter[col] != -1 && count[col][resLetter[col]] == 0) {
                letters[p] = resLetter[col];
                counts[p] = 0;
            }
            colLetters[col] = letters;
            colCounts[col] = counts;
        }

        return dfs(0, 0);
    }

    private boolean dfs(int col, int carry) {
        if (col == maxLen) return carry == 0;
        return assign(col, carry, 0, 0);
    }

    private boolean assign(int col, int carry, int idx, int sum) {
        int[] letters = colLetters[col];
        if (idx == letters.length) {
            int r = resLetter[col];
            int resDigit = (r == -1) ? 0 : digit[r];
            int diff = sum + carry - resDigit;
            if (diff % 10 != 0) return false;
            return dfs(col + 1, diff / 10);
        }

        int letter = letters[idx];
        int cnt = colCounts[col][idx];
        if (digit[letter] != -1) {
            return assign(col, carry, idx + 1, sum + cnt * digit[letter]);
        }

        int start = leading[letter] ? 1 : 0;
        for (int d = start; d <= 9; d++) {
            int bit = 1 << d;
            if ((used & bit) != 0) continue;
            used |= bit;
            digit[letter] = d;
            if (assign(col, carry, idx + 1, sum + cnt * d)) return true;
            digit[letter] = -1;
            used &= ~bit;
        }
        return false;
    }
}
