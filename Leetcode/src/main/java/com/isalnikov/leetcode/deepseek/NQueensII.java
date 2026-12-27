/**
 * LeetCode 52 — N-Queens II (Hard).
 * https://leetcode.com/problems/n-queens-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class NQueensII {

    private int count = 0;

    /**
     * Задача: количество расстановок n ферзей без взаимных атак.
     *
     * Инсайт: бэктрекинг по строкам; свободные столбцы строки = ~(cols|d1|d2) & mask.
     * Диагонали сдвигаются при переходе вниз: (d1|bit)<<1 и (d2|bit)>>1.
     *
     * Время O(n!) с отсечением, дополнительная память O(n) (стек).
     */
    public int totalNQueens(int n) {
        count = 0;
        backtrack(0, n, 0, 0, 0);
        return count;
    }

    private void backtrack(int row, int n, int cols, int d1, int d2) {
        if (row == n) { count++; return; }
        int all = ~(cols | d1 | d2) & ((1 << n) - 1);
        while (all != 0) {
            int bit = all & (-all);
            all ^= bit;
            backtrack(row + 1, n, cols | bit, (d1 | bit) << 1, (d2 | bit) >> 1);
        }
    }
}
