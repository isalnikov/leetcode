/*
 * Alternative solution by qwen4-multilingual (LeetCode 51. n-queens).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a4a8d1affefFuBoyvSUm7wa4 (LC51 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 51 «N-Ферзей»: расставить n ферзей на доске n×n так,
    // чтобы никакие две не били друг друга (строка, столбец, диагонали).
    // Идея: расстановка по одной ферзю на строку (строка i = уровень рекурсии).
    // Занятость столбца и обеих диагоналей проверяется за O(1):
    //   главная диагональ: r - c (сдвиг +n), побочная: r + c.
    // Если в строке i нет свободного столбца — откат (backtracking).
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        int[] pos = new int[n];            // pos[i] — столбец ферзя в строке i, -1 = пусто
        Arrays.fill(pos, -1);
        boolean[] col = new boolean[n];    // занятые столбцы
        boolean[] d1 = new boolean[2 * n]; // занятые диагонали r-c+n
        boolean[] d2 = new boolean[2 * n]; // занятые диагонали r+c
        backtrack(0, n, pos, col, d1, d2, res);
        return res;
    }

    private void backtrack(int row, int n, int[] pos, boolean[] col,
                           boolean[] d1, boolean[] d2, List<List<String>> res) {
        if (row == n) {                    // все ферзи расставлены — фиксируем решение
            char[] boardRow = new char[n];
            Arrays.fill(boardRow, '.');
            List<String> board = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                boardRow[pos[i]] = 'Q';
                board.add(new String(boardRow));
                boardRow[pos[i]] = '.';    // откатываем символ для следующей строки
            }
            res.add(board);
            return;
        }
        for (int c = 0; c < n; c++) {
            int i1 = row - c + n, i2 = row + c;
            if (col[c] || d1[i1] || d2[i2]) continue; // клетка под боем — пропускаем
            pos[row] = c; col[c] = d1[i1] = d2[i2] = true; // ставим ферзя
            backtrack(row + 1, n, pos, col, d1, d2, res);   // идём в следующую строку
            pos[row] = -1; col[c] = d1[i1] = d2[i2] = false; // откат
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический бэктрекинг по строкам: один ферзь на строку, занятость столбцов и диагоналей через `boolean[]` (проверка O(1)), полный откат при тупике. Known technique — стандартная задача на backtracking; ничего не подглядывал, решение написал сам. Сложность: O(n!) узлов дерева поиска (на практике резко меньше из-за отсечений), память O(n) без учёта вывода; для n ≤ 9 — мгновенно.
 */
