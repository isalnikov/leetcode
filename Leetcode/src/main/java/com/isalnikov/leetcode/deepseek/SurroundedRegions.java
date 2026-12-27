/**
 * LeetCode 130 — Surrounded Regions (Medium).
 * https://leetcode.com/problems/surrounded-regions/
 * Accepted (Java). Выбрано арбитром GhostLine (итеративный обход — без риска переполнения стека).
 */
package com.isalnikov.leetcode.deepseek;

public class SurroundedRegions {

    /**
     * Задача: захватить окружённые области (внутренние 'O' → 'X') на месте.
     *
     * Инсайт: 'O', соединённая с границей, не может быть окружена — обходим от
     * граничных 'O' (итеративно, помечая '#'), затем оставшиеся 'O'→'X', '#'→'O'.
     *
     * Время O(m*n), память O(m*n).
     */
    public void solve(char[][] board) {
        if (board == null || board.length == 0) return;
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; i++) { dfs(board, i, 0); dfs(board, i, n - 1); }
        for (int j = 0; j < n; j++) { dfs(board, 0, j); dfs(board, m - 1, j); }
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') board[i][j] = 'X';
                else if (board[i][j] == '#') board[i][j] = 'O';
            }
    }

    private void dfs(char[][] board, int sr, int sc) {
        int m = board.length, n = board[0].length;
        if (board[sr][sc] != 'O') return;
        int[] stack = new int[2 * m * n];
        int top = 0;
        stack[top++] = sr * n + sc;
        board[sr][sc] = '#';
        int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};
        while (top > 0) {
            int code = stack[--top];
            int r = code / n, c = code % n;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && board[nr][nc] == 'O') {
                    board[nr][nc] = '#';
                    stack[top++] = nr * n + nc;
                }
            }
        }
    }
}
