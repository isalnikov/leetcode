/**
 * LeetCode 79 — Word Search (Medium).
 * https://leetcode.com/problems/word-search/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class WordSearch {

    /**
     * Задача: существует ли слово в сетке (4-соседние клетки, каждая не более раза).
     *
     * Инсайт: перебор стартовых клеток + DFS; клетка временно помечается '#'
     * (посещена) и восстанавливается при откате — без extra visited-матрицы.
     *
     * Время O(R*C*4^L), память O(L).
     */
    public boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++)
            for (int c = 0; c < board[0].length; c++)
                if (dfs(board, word, r, c, 0)) return true;
        return false;
    }

    private boolean dfs(char[][] b, String w, int r, int c, int idx) {
        if (idx == w.length()) return true;
        if (r < 0 || r >= b.length || c < 0 || c >= b[0].length) return false;
        if (b[r][c] != w.charAt(idx)) return false;
        char saved = b[r][c];
        b[r][c] = '#';
        boolean found = dfs(b, w, r + 1, c, idx + 1) || dfs(b, w, r - 1, c, idx + 1)
                     || dfs(b, w, r, c + 1, idx + 1) || dfs(b, w, r, c - 1, idx + 1);
        b[r][c] = saved;
        return found;
    }
}
