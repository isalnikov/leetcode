/**
 * LeetCode 329 — Longest Increasing Path in a Matrix (Hard).
 * https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LongestIncreasingPathInAMatrix {

    private int[][] matrix, memo;
    private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};

    /**
     * Задача: длина.maxLength строго возрастающего пути (4-направления, строго больше).
     *
     * Инсайт (DFS + мемоизация): из каждой клетки — 1 + max(путь из большего соседа);
     * строгий рост ⇒ ациклично, visited не нужен.
     *
     * Время O(m*n), память O(m*n).
     */
    public int longestIncreasingPath(int[][] matrix) {
        this.matrix = matrix;
        int m = matrix.length, n = matrix[0].length;
        this.memo = new int[m][n];
        int best = 0;
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) best = Math.max(best, dfs(i, j));
        return best;
    }

    private int dfs(int i, int j) {
        if (memo[i][j] != 0) return memo[i][j];
        int res = 1;
        for (int[] d : DIRS) {
            int ni = i + d[0], nj = j + d[1];
            if (ni >= 0 && ni < matrix.length && nj >= 0 && nj < matrix[0].length && matrix[ni][nj] > matrix[i][j])
                res = Math.max(res, 1 + dfs(ni, nj));
        }
        memo[i][j] = res;
        return res;
    }
}
