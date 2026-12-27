/**
 * LeetCode 1591 — Strange Printer II (Hard).
 * https://leetcode.com/problems/strange-printer-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры true/true/false + 21 297 сеток m,n<=3, colors<=3 против перебора порядков печати.
 *
 * ЧТО: сетка m,n<=60, цвета 1..60; каждый цвет печатается не более раза как
 * прямоугольник, затирая старые; можно ли напечатать targetGrid.
 *
 * ПОЧЕМУ: bbox(c); чужая клетка d внутри bbox(c) → d печатается после c:
 * ребро c→d; граф ацикличен ⇔ печатаемо (топологический порядок bbox);
 * Кан; O(60*m*n).
 *
 * МИНИ-ПРИМЕР: шахматка 1/2 3x3 → цикл 1↔2 → false; пример1 1→2 → true;
 * пример2 → true.
 * Сложность: O(60*m*n) время, O(60^2) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StrangePrinterII {

    /**
     * Bbox цветов + граф зависимостей + проверка ацикличности (Кан).
     */
    public boolean isPrintable(int[][] targetGrid) {
        int m = targetGrid.length;
        int n = targetGrid[0].length;
        final int COLORS = 60;

        int[] minR = new int[COLORS + 1];
        int[] maxR = new int[COLORS + 1];
        int[] minC = new int[COLORS + 1];
        int[] maxC = new int[COLORS + 1];
        Arrays.fill(minR, m);
        Arrays.fill(minC, n);
        Arrays.fill(maxR, -1);
        Arrays.fill(maxC, -1);
        boolean[] present = new boolean[COLORS + 1];
        int colorCount = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int v = targetGrid[r][c];
                if (!present[v]) {
                    present[v] = true;
                    colorCount++;
                }
                minR[v] = Math.min(minR[v], r);
                maxR[v] = Math.max(maxR[v], r);
                minC[v] = Math.min(minC[v], c);
                maxC[v] = Math.max(maxC[v], c);
            }
        }

        boolean[][] edge = new boolean[COLORS + 1][COLORS + 1];
        int[] indegree = new int[COLORS + 1];

        for (int v = 1; v <= COLORS; v++) {
            if (!present[v]) continue;
            for (int r = minR[v]; r <= maxR[v]; r++) {
                for (int c = minC[v]; c <= maxC[v]; c++) {
                    int u = targetGrid[r][c];
                    if (u != v && !edge[v][u]) {
                        edge[v][u] = true;
                        indegree[u]++;
                    }
                }
            }
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int v = 1; v <= COLORS; v++) {
            if (present[v] && indegree[v] == 0) {
                queue.add(v);
            }
        }

        int processed = 0;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            processed++;
            for (int u = 1; u <= COLORS; u++) {
                if (edge[v][u] && --indegree[u] == 0) {
                    queue.add(u);
                }
            }
        }

        return processed == colorCount;
    }
}
