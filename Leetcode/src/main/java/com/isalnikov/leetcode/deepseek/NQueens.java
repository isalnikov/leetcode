/**
 * LeetCode 51 — N-Queens (Hard).
 * https://leetcode.com/problems/n-queens/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueens {

    private int n;
    private boolean[] cols, diag1, diag2;
    private int[] pos;
    private List<List<String>> res;

    /**
     * Задача: все расстановки n ферзей так, чтобы они не били друг друга.
     *
     * Инсайт: бэктрекинг по строкам (один ферзь на строку); конфликт проверяется
     * за O(1) через boolean[] столбцов и двух диагоналей (r-c+n-1, r+c).
     *
     * Время O(n!) с обрезкой, дополнительная память O(n).
     */
    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        cols = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];
        pos = new int[n];
        res = new ArrayList<>();
        backtrack(0);
        return res;
    }

    private void backtrack(int r) {
        if (r == n) { res.add(build()); return; }
        for (int c = 0; c < n; c++) {
            int d1 = r - c + n - 1, d2 = r + c;
            if (cols[c] || diag1[d1] || diag2[d2]) continue;
            cols[c] = diag1[d1] = diag2[d2] = true;
            pos[r] = c;
            backtrack(r + 1);
            cols[c] = diag1[d1] = diag2[d2] = false;
        }
    }

    private List<String> build() {
        List<String> board = new ArrayList<>(n);
        for (int r = 0; r < n; r++) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[pos[r]] = 'Q';
            board.add(new String(row));
        }
        return board;
    }
}
