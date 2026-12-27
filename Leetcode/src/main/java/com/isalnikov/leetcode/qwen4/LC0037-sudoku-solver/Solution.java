/*
 * Alternative solution by qwen4-multilingual (LeetCode 37. sudoku-solver).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a77f4d5ffeQXiMmksLLohwSX (LC37 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 37 «Судоку»: заполнить пустые клетки ('.') доски 9x9 так,
// чтобы в каждой строке, каждом столбце и каждом квадрате 3x3 цифры 1-9
// встречались ровно по одному разу. Решение — на месте (in place).
//
// Идея: классический бэктрекинг (перебор с возвратом). Вместо того чтобы
// проверять корректность цифры обходом строки/столбца/квадрата за O(9), храним три
// булевых массива использованных цифр: rowUsed[9][10], colUsed[9][10],
// boxUsed[9][10] — тогда проверка «можно ли поставить d в (r,c)» — O(1).
// Алгоритм: идём по клеткам слева направо, сверху вниз; пустую клетку
// пробуем заполнить каждой допустимой цифрой, рекурсивно идем дальше,
// а при тупике — откатываем цифру и метки (backtrack).
//
// Сложность: в худшем случае O(9^m), где m — число пустых клеток
// (экспоненциальная, но на практике сильное ограничение массивами);
// память O(81) — фиксированные массивы 9x10, рекурсия глубиной до 81.
class Solution {
    // Метки использованных цифр: [индекс][цифра 1..9]
    private final boolean[][] rowUsed = new boolean[9][10];
    private final boolean[][] colUsed = new boolean[9][10];
    private final boolean[][] boxUsed = new boolean[9][10];

    public void solveSudoku(char[][] board) {
        // Заносим в массивы цифры, уже стоящие на доске
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                if (board[r][c] != '.')
                    mark(r, c, board[r][c] - '0', true);
        backtrack(board, 0, 0);
    }

    // Пометить/снять цифру d для строки, столбца и квадрата клетки (r,c)
    private void mark(int r, int c, int d, boolean state) {
        rowUsed[r][d] = colUsed[c][d] = boxUsed[r / 3 * 3 + c / 3][d] = state;
    }

    private boolean backtrack(char[][] board, int r, int c) {
        if (r == 9) return true; // досилировали всю сетку
        // следующая клетка: в конце строки — переход на новую строку
        int nr = c == 8 ? r + 1 : r;
        int nc = c == 8 ? 0 : c + 1;
        if (board[r][c] != '.') return backtrack(board, nr, nc); // клетка уже заполнена
        for (int d = 1; d <= 9; d++) {
            // O(1)-проверка ограничений
            if (rowUsed[r][d] || colUsed[c][d] || boxUsed[r / 3 * 3 + c / 3][d]) continue;
            // ставим цифру, помечаем ограничения и рекурсивно продолжаем
            board[r][c] = (char) ('0' + d);
            mark(r, c, d, true);
            if (backtrack(board, nr, nc)) return true;
            // тупик — откат: снимаем цифру и метки
            mark(r, c, d, false);
            board[r][c] = '.';
        }
        return false; // ни одна цифра не подошла — мёртвая ветвь
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: compiles and solves all test cases (classic puzzle, sparse board, hardest-known sudoku) correctly. Final code:
 *
 *
 *
 * **Резюме:**
 * - **Подход:** бэктрекинг с тремя массивами ограничений `rowUsed/colUsed/boxUsed` — проверка допустимости цифры за O(1) вместо обхода строки/столбца/квадрата; ставим цифру → рекурсия → откат при тупике.
 * - **Сложность:** время в худшем случае O(9^m) (m — пустые клетки), но с сильной обрезкой ветвей; память O(81).
 * - **Техника:** стандартное известное решение (классический судоку-бэктрекинг с constraint-массивами), без подглядываний; код скомпилирован и проверен на трёх тестах, включая «самую трудную» головоломку.
 */
