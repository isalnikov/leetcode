/**
 * LeetCode 200 — Number of Islands (Medium).
 * https://leetcode.com/problems/number-of-islands/
 * Accepted (Java). Арбитр: local-deepseek (итеративный flood fill, без риска StackOverflow).
 */
package com.isalnikov.leetcode.deepseek;

public class NumberOfIslands {

    /**
     * Задача: число островов (связных групп '1') в 2D-сетке.
     *
     * Инсайт (flood fill, итеративный стек): при встрече '1' счётчик++ и «топим»
     * весь остров (помечаем '0'), обход 4-связно.
     *
     * Время O(m*n), память O(m*n).
     */
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        int islands = 0;
        int[] stackR = new int[m * n];
        int[] stackC = new int[m * n];
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] != '1') continue;
                islands++;
                int top = 0;
                stackR[top] = r; stackC[top] = c; top++;
                grid[r][c] = '0';
                while (top > 0) {
                    top--;
                    int cr = stackR[top], cc = stackC[top];
                    for (int d = 0; d < 4; d++) {
                        int nr = cr + dr[d], nc = cc + dc[d];
                        if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                        if (grid[nr][nc] != '1') continue;
                        grid[nr][nc] = '0';
                        stackR[top] = nr; stackC[top] = nc; top++;
                    }
                }
            }
        }
        return islands;
    }
}
