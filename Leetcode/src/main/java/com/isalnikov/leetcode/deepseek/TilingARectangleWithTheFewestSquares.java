/**
 * LeetCode 1240 — Tiling a Rectangle with the Fewest Squares (Hard).
 * https://leetcode.com/problems/tiling-a-rectangle-with-the-fewest-squares/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 5, 6 + таблица 1..13x1..13, 12x13 ~6 мс.
 *
 * ЧТО: n x m (<=13); минимум квадратов с целыми сторонами для замощения.
 *
 * ПОЧЕМУ: DFS по профилю h[j] (высота заполнения столбца); всегда берём самый
 * низкий (при равенстве левый) столбец; квадрат s x s ставим туда, где
 * s <= min(n-minH, len подряд столбцов высоты minH); перебор от больших к
 * меньшим; мемоизация профиля (4 бита на столбец в long) + отсечение used>=best.
 *
 * МИНИ-ПРИМЕР: 2x3 → 3 (квадрат 2x2 + два 1x1).
 * Сложность: экспоненциальная, но с мемоизацией/отсечением быстро для <=13.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;

public class TilingARectangleWithTheFewestSquares {

    private int n, m, best;
    private int[] h;
    private HashMap<Long, Integer> memo;

    /**
     * DFS по профилю высот столбцов + мемоизация.
     */
    public int tilingRectangle(int n, int m) {
        if (n > m) {
            int t = n;
            n = m;
            m = t;
        }
        this.n = n;
        this.m = m;
        this.best = n * m;
        this.h = new int[m];
        this.memo = new HashMap<>();
        dfs(0);
        return best;
    }

    private void dfs(int used) {
        if (used >= best) return;

        long key = encode();
        Integer prev = memo.get(key);
        if (prev != null && prev <= used) return;
        memo.put(key, used);

        int minH = n, left = -1;
        for (int i = 0; i < m; i++) {
            if (h[i] < minH) {
                minH = h[i];
                left = i;
            }
        }

        if (minH == n) {
            best = used;
            return;
        }

        int len = 1;
        while (left + len < m && h[left + len] == minH) len++;
        int maxSide = Math.min(n - minH, len);

        for (int s = maxSide; s >= 1; s--) {
            for (int j = left; j < left + s; j++) h[j] += s;
            dfs(used + 1);
            for (int j = left; j < left + s; j++) h[j] -= s;
        }
    }

    private long encode() {
        long key = 0;
        for (int x : h) key = (key << 4) | x;
        return key;
    }
}
