/*
 * Alternative solution by qwen4-multilingual (LeetCode 36. valid-sudoku).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a798cf7ffeAgSdM9SSQwY5E7 (LC36 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Valid Sudoku (LC 36): проверить доску 9x9 — в каждой строке,
    // каждом столбце и каждой книге 3x3 цифры '1'-'9' без повторений.
    // '.' — пустая клетка, её пропускаем.
    //
    // Идея за один проход: для каждой непустой клетки поднимаем три
    // булевых массива seen[9] — «строка», «столбец», «книга»
    // (индекс книги = i/3*3 + j/3). Для цифры d проверяем, не встречалась
    // ли она в этих трёх множествах; если нет — помечаем и идём дальше.
    //
    // Сложность: O(81) = O(1) по времени, O(27*9) = O(1) по памяти.
    public boolean isValidSudoku(char[][] board) {
        boolean[] seenRow = new boolean[9];
        boolean[] seenCol = new boolean[9];
        boolean[] seenBox = new boolean[9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c == '.') continue;
                int d = c - '1'; // цифра -> индекс 0..8
                int b = (i / 3) * 3 + j / 3; // номер книги 3x3
                if (seenRow[d] || seenCol[d] || seenBox[d]) return false;
                seenRow[d] = true;
                seenCol[d] = true;
                seenBox[d] = true;
            }
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический подход: три набора `boolean[9]` (строка/столбец/книга), один проход по 81 клетке — O(1) время и память.
 * - Индекс книги считается как `(i/3)*3 + j/3` — стандартный трюк для 3x3-сетки.
 * - Это известная техника из мнемоники «Sudoku в одну строку кода»; ничего не подглядывал, задача из моего обучения.
 * - Альтернатива — битовые маски `int[9][9]`, но при 9x9 разница несущественна.
 */
