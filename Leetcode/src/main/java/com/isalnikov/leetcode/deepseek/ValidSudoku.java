/**
 * LeetCode 36 — Valid Sudoku (Medium).
 * https://leetcode.com/problems/valid-sudoku/
 * Accepted (Java). Выбрано арбитром GhostLine: вариант qwen4 содержал баг
 * (единые seen-массивы без сброса на строку/столбец/бокс), вариант local-deepseek корректен.
 */
package com.isalnikov.leetcode.deepseek;

public class ValidSudoku {

    /**
     * Задача: проверить доску 9x9 — в каждой строке, каждом столбце и каждом
     * блоке 3x3 цифры '1'-'9' без повторов ('.' — пустая клетка).
     *
     * Инсайт: один проход по 81 клетке; три массива-флага seenRow[i][d],
     * seenCol[j][d], seenBox[b][d], где d = c - '1', b = (i/3)*3 + j/3.
     * Повтор цифры в своей строке/столбце/блоке → false.
     *
     * Время O(81) = O(1), память O(1).
     */
    public boolean isValidSudoku(char[][] board) {
        boolean[][] seenRow = new boolean[9][9];
        boolean[][] seenCol = new boolean[9][9];
        boolean[][] seenBox = new boolean[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c == '.') continue;
                int d = c - '1';
                int b = (i / 3) * 3 + (j / 3);
                if (seenRow[i][d] || seenCol[j][d] || seenBox[b][d]) return false;
                seenRow[i][d] = seenCol[j][d] = seenBox[b][d] = true;
            }
        }
        return true;
    }
}
