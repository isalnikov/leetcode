/*
 * Alternative solution by qwen4-multilingual (LeetCode 79. word-search).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a1d9bb3ffegXhfxP5Cq77EBl (LC79 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 79 "Word Search": на доске char[][] найти слово, идя по 4-соседним
    // клеткам (вверх/вниз/влево/вправо), каждую клетку можно использовать
    // не более одного раза.
    //
    // Идея: DFS + backtracking. Пробуем каждую клетку как старт; рекурсивно
    // Matching символы слова по порядку. Клетку помечаем временным '#'
    // (посещена), рекурсируем в 4 направления, при возврате — восстанавливаем
    // символ. '#' не требует отдельной матрицы visited.
    //
    // Сложность: время O(m*n*3^L) — из каждой клетки до 3 продолжений
    // (куда пришли не возвращаемся), L = длина слова; память O(L) на стек.
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (dfs(board, word, i, j, 0)) return true;
        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int j, int k) {
        // Границы; символ совпал — продвигаемся, дошли до конца — успех.
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length
                || board[i][j] != word.charAt(k)) return false;
        if (k == word.length() - 1) return true;
        // Помечаем клетку как посещённую и идём в 4 стороны.
        char tmp = board[i][j];
        board[i][j] = '#';
        boolean found = dfs(board, word, i + 1, j, k + 1)
                || dfs(board, word, i - 1, j, k + 1)
                || dfs(board, word, i, j + 1, k + 1)
                || dfs(board, word, i, j - 1, k + 1);
        // Backtracking: возвращаем символ как было.
        board[i][j] = tmp;
        return found;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический DFS с бэктрекингом: каждая клетка — возможный старт, рекурсия по 4 направлениям с восстановлением символа.
 * - Для запрета повторного использования клетки символ временно заменяется на `#` — без дополнительной памяти `visited`.
 * - Время: O(m·n·3^L), память: O(L) (стек рекурсии), где L — длина слова.
 * - Приём известный (стандартная задача на бэктрекинг), без подглядываний; мелкие оптимизации (ранний выход через `||`) уже включены.
 */
