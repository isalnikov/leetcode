/**
 * LeetCode 37 — Sudoku Solver (Hard).
 * https://leetcode.com/problems/sudoku-solver/
 * Accepted (Java). Арбитр: подход qwen4 (рекурсия по (r,c)); массивы ограничений
 * сделаны локальными (а не полями) — устойчиво к переиспользованию объекта раннером.
 */
package com.isalnikov.leetcode.deepseek;

public class SudokuSolver {

    /**
     * Задача: решить судоку 9x9 in-place (единственное решение гарантировано).
     *
     * Инсайт: бэктрекинг + массивы ограничений rowUsed/colUsed/boxUsed дают O(1)
     * проверку «можно ли поставить d». Ставим цифру, рекурсируем, при тупике — откат.
     * Массивы локальные, чтобы serial-раннер мог вызывать метод многократно.
     *
     * Время O(9^m) в худшем (m — пустых клеток) с сильной обрезкой, память O(81).
     */
    public void solveSudoku(char[][] board) {
        boolean[][] rowUsed = new boolean[9][10];
        boolean[][] colUsed = new boolean[9][10];
        boolean[][] boxUsed = new boolean[9][10];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int d = board[r][c] - '0';
                    rowUsed[r][d] = colUsed[c][d] = boxUsed[r / 3 * 3 + c / 3][d] = true;
                }
            }
        }
        backtrack(board, 0, 0, rowUsed, colUsed, boxUsed);
    }

    private boolean backtrack(char[][] b, int r, int c,
                              boolean[][] rowUsed, boolean[][] colUsed, boolean[][] boxUsed) {
        if (r == 9) return true;
        int nr = c == 8 ? r + 1 : r, nc = c == 8 ? 0 : c + 1;
        if (b[r][c] != '.') return backtrack(b, nr, nc, rowUsed, colUsed, boxUsed);
        int box = r / 3 * 3 + c / 3;
        for (int d = 1; d <= 9; d++) {
            if (rowUsed[r][d] || colUsed[c][d] || boxUsed[box][d]) continue;
            b[r][c] = (char) ('0' + d);
            rowUsed[r][d] = colUsed[c][d] = boxUsed[box][d] = true;
            if (backtrack(b, nr, nc, rowUsed, colUsed, boxUsed)) return true;
            rowUsed[r][d] = colUsed[c][d] = boxUsed[box][d] = false;
            b[r][c] = '.';
        }
        return false;
    }
}
