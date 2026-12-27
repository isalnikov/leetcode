/**
 * LeetCode 864 — Shortest Path to Get All Keys (Hard).
 * https://leetcode.com/problems/shortest-path-to-get-all-keys/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 8, 6, -1 + 3000 случайных малых сеток против BFS.
 *
 * ЧТО: сетка m x n: '.' пусто, '#' стена, '@' старт, 'a'..'f' ключи,
 * 'A'..'F' замки; собрать все ключи (k<=6) за минимум шагов или -1.
 *
 * ПОЧЕМУ: BFS по состояниям (r, c, mask): маска собранных ключей (<=64);
 * замок проходим только при установленном бите; на ключе ставим бит;
 * visited[m][n][1<<k] отсекает повторы; первая маска fullMask — минимум.
 *
 * МИНИ-ПРИМЕР: ["@.a..","###.#","b.A.B"] → 8: '@'→(0,1)→'a'→(0,3)→(1,3)
 *   →(2,3)→'A'→(2,1)→'b' (8 шагов). ["@Aa"] → -1 (ключ за замком).
 * Сложность: O(m*n*2^k) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Queue;

public class ShortestPathToGetAllKeys {

    /**
     * BFS по (r, c, mask).
     */
    public int shortestPathAllKeys(String[] grid) {
        int m = grid.length;
        int n = grid[0].length();
        int sr = 0, sc = 0;
        int k = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                char ch = grid[r].charAt(c);
                if (ch == '@') {
                    sr = r;
                    sc = c;
                } else if (ch >= 'a' && ch <= 'f') {
                    k++;
                }
            }
        }
        int fullMask = (1 << k) - 1;
        if (fullMask == 0) return 0;
        boolean[][][] visited = new boolean[m][n][1 << k];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{sr, sc, 0, 0});
        visited[sr][sc][0] = true;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0], c = cur[1], mask = cur[2], dist = cur[3];
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                char ch = grid[nr].charAt(nc);
                if (ch == '#') continue;
                if (ch >= 'A' && ch <= 'F') {
                    int keyBit = 1 << (ch - 'A');
                    if ((mask & keyBit) == 0) continue;
                }
                int newMask = mask;
                if (ch >= 'a' && ch <= 'f') {
                    newMask |= 1 << (ch - 'a');
                }
                if (visited[nr][nc][newMask]) continue;
                if (newMask == fullMask) return dist + 1;
                visited[nr][nc][newMask] = true;
                queue.offer(new int[]{nr, nc, newMask, dist + 1});
            }
        }
        return -1;
    }
}
