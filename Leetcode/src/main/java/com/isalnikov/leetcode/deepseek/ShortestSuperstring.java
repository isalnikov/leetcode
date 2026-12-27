/**
 * LeetCode 943 — Find the Shortest Superstring (Hard).
 * https://leetcode.com/problems/find-the-shortest-superstring/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 17 и 16 + 3000 случайных тестов против перебора перестановок.
 *
 * ЧТО: n<=12 слов длины <=20; вернуть любую кратчайшую строку, содержащую
 * все слова как подстроки.
 *
 * ПОЧЕМУ: удаляем слова-подстроки других (дубликаты — оставляем меньший
 * индекс); overlap[i][j] — макс. суффикс i == префикс j; bitmask TSP:
 * dp[mask][last] — макс. суммарное перекрытие цепочки из mask, кончая last;
 * parent для восстановления; сборка: первое слово целиком, далее хвосты.
 *
 * МИНИ-ПРИМЕР: ["alex","loves","leetcode"] → "alexlovesleetcode" (17);
 *   ["catg","ctaagt","gcta","ttca","atgcatc"] → "gctaagttcatgcatc" (16).
 * Сложность: O(2^m * m^2) время, O(2^m * m) память; m<=12.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ShortestSuperstring {

    /**
     * Bitmask TSP по перекрытиям слов + восстановление порядка.
     */
    public String shortestSuperstring(String[] words) {
        int n = words.length;

        boolean[] removed = new boolean[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                if (words[j].contains(words[i])
                        && (words[j].length() > words[i].length()
                            || (words[j].length() == words[i].length() && j < i))) {
                    removed[i] = true;
                    break;
                }
            }
        }
        List<String> act = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!removed[i]) act.add(words[i]);
        }
        int m = act.size();
        if (m == 0) return "";
        if (m == 1) return act.get(0);

        int[][] ov = new int[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                if (i == j) continue;
                String a = act.get(i), b = act.get(j);
                int maxK = Math.min(a.length(), b.length());
                for (int k = maxK; k >= 1; k--) {
                    if (a.regionMatches(a.length() - k, b, 0, k)) {
                        ov[i][j] = k;
                        break;
                    }
                }
            }
        }

        int full = 1 << m;
        int[][] dp = new int[full][m];
        int[][] par = new int[full][m];
        for (int[] row : dp) Arrays.fill(row, -1);
        for (int[] row : par) Arrays.fill(row, -1);
        for (int i = 0; i < m; i++) {
            dp[1 << i][i] = 0;
        }
        for (int mask = 1; mask < full; mask++) {
            for (int last = 0; last < m; last++) {
                if ((mask & (1 << last)) == 0 || dp[mask][last] < 0) continue;
                for (int next = 0; next < m; next++) {
                    if ((mask & (1 << next)) != 0) continue;
                    int nm = mask | (1 << next);
                    int val = dp[mask][last] + ov[last][next];
                    if (val > dp[nm][next]) {
                        dp[nm][next] = val;
                        par[nm][next] = last;
                    }
                }
            }
        }

        int best = 0;
        for (int last = 0; last < m; last++) {
            if (dp[full - 1][last] > dp[full - 1][best]) best = last;
        }
        List<Integer> order = new ArrayList<>();
        int mask = full - 1, last = best;
        while (true) {
            order.add(last);
            if (par[mask][last] == -1) break;
            int p = par[mask][last];
            mask ^= (1 << last);
            last = p;
        }
        Collections.reverse(order);

        StringBuilder sb = new StringBuilder();
        int prev = order.get(0);
        sb.append(act.get(prev));
        for (int t = 1; t < order.size(); t++) {
            int cur = order.get(t);
            sb.append(act.get(cur).substring(ov[prev][cur]));
            prev = cur;
        }
        return sb.toString();
    }
}
