/**
 * LeetCode 289 — Game of Life (Medium).
 * https://leetcode.com/problems/game-of-life/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class GameOfLife {

    /**
     * Задача: Game of Life Конвея in-place.
     *
     * Инсайт (битовая кодировка): бит 0 = текущее состояние, бит 1 = следующее;
     * соседи по &1; после проходов >>=1.
     *
     * Время O(m*n), память O(1).
     */
    public void gameOfLife(int[][] board) {
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int neighbors = 0;
                for (int di = -1; di <= 1; di++) {
                    for (int dj = -1; dj <= 1; dj++) {
                        if (di == 0 && dj == 0) continue;
                        int nr = i + di, nc = j + dj;
                        if (nr >= 0 && nr < m && nc >= 0 && nc < n) neighbors += board[nr][nc] & 1;
                    }
                }
                int current = board[i][j] & 1;
                boolean nextAlive = (current == 1) ? (neighbors == 2 || neighbors == 3) : (neighbors == 3);
                if (nextAlive) board[i][j] |= 2;
            }
        }
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                board[i][j] >>= 1;
    }
}
