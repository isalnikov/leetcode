/**
 * LeetCode 1044 — Longest Duplicate Substring (Hard).
 * https://leetcode.com/problems/longest-duplicate-substring/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры "ana", "" + 600 случайных строк n<=200 против брутфорса,
 * стресс n=30000 (~8-14 мс).
 *
 * ЧТО: самая длинная подстрока, встречающаяся >= 2 раз (перекрытия можно),
 * или "" если нет; n<=3e4.
 *
 * ПОЧЕМУ: суффиксный автомат (SAM): состояние = класс endpos, occ = размер
 * endpos (число вхождений); повторяется >=2 раз ⇔ occ>=2; ответ — max len[v]
 * при occ>=2, восстановление по firstPos. O(n) время и память, без коллизий.
 *
 * МИНИ-ПРИМЕР: "banana": состояние "ana" имеет occ=2, len=3, firstPos=3
 *   → s.substring(1,4)="ana". "abcd": все occ=1 → "".
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class LongestDuplicateSubstring {

    /**
     * Суффиксный автомат + распространение occ по суффиксным ссылкам.
     */
    public String longestDupSubstring(String s) {
        int n = s.length();
        if (n < 2) return "";

        int maxStates = 2 * n;
        int[][] next = new int[maxStates][26];
        int[] link = new int[maxStates];
        int[] len = new int[maxStates];
        int[] firstPos = new int[maxStates];
        int[] occ = new int[maxStates];

        Arrays.fill(link, -1);
        int size = 1;
        int last = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int cur = size++;
            len[cur] = len[last] + 1;
            firstPos[cur] = i;
            occ[cur] = 1;

            int p = last;
            while (p != -1 && next[p][c] == 0) {
                next[p][c] = cur;
                p = link[p];
            }
            if (p == -1) {
                link[cur] = 0;
            } else {
                int q = next[p][c];
                if (len[p] + 1 == len[q]) {
                    link[cur] = q;
                } else {
                    int clone = size++;
                    len[clone] = len[p] + 1;
                    next[clone] = Arrays.copyOf(next[q], 26);
                    link[clone] = link[q];
                    firstPos[clone] = firstPos[q];

                    while (p != -1 && next[p][c] == q) {
                        next[p][c] = clone;
                        p = link[p];
                    }
                    link[q] = clone;
                    link[cur] = clone;
                }
            }
            last = cur;
        }

        int[] cnt = new int[n + 1];
        for (int v = 0; v < size; v++) {
            cnt[len[v]]++;
        }
        for (int i = 1; i <= n; i++) {
            cnt[i] += cnt[i - 1];
        }
        int[] order = new int[size];
        for (int v = 0; v < size; v++) {
            order[--cnt[len[v]]] = v;
        }

        for (int i = size - 1; i > 0; i--) {
            int v = order[i];
            occ[link[v]] += occ[v];
        }

        int bestLen = 0;
        int bestPos = 0;
        for (int v = 1; v < size; v++) {
            if (occ[v] >= 2 && len[v] > bestLen) {
                bestLen = len[v];
                bestPos = firstPos[v];
            }
        }

        return bestLen == 0 ? "" : s.substring(bestPos - bestLen + 1, bestPos + 1);
    }
}
