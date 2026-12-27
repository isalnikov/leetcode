/*
 * Alternative solution by qwen4-multilingual (LeetCode 130. surrounded-regions).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d784c0c71ffe4pfF0tEAs8ZZHF (LC130 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 130: «Захваченные области».
    // Поле из 'X' и 'O'. Все 'O', не связанные с 'O' на границе поля,
    // должны стать 'X' (замениться на 'X') на месте.
    //
    // Идея: обход из каждой 'O' на границе — такие 'O' и всё, к чему
    // они прилены по 4 направлениям, SAFE (не захватываются).
    // Помечаем их '#' через DFS, затем: оставшиеся 'O' -> 'X', '#' -> 'O'.
    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) return;
        int m = board.length, n = board[0].length;

        // DFS от граничных 'O': помечаем безопасные ячейки '#'
        for (int i = 0; i < m; i++) {
            dfs(board, i, 0, m, n);
            dfs(board, i, n - 1, m, n);
        }
        for (int j = 1; j < n - 1; j++) {
            dfs(board, 0, j, m, n);
            dfs(board, m - 1, j, m, n);
        }

        // Финальный проход: 'O' -> 'X' (захвачены), '#' -> 'O' (восстановить)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') board[i][j] = 'X';
                else if (board[i][j] == '#') board[i][j] = 'O';
            }
        }
    }

    private void dfs(char[][] board, int i, int j, int m, int n) {
        if (i < 0 || i >= m || j < 0 || j >= n || board[i][j] != 'O') return;
        board[i][j] = '#';
        dfs(board, i + 1, j, m, n);
        dfs(board, i - 1, j, m, n);
        dfs(board, i, j + 1, m, n);
        dfs(board, i, j - 1, m, n);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Подход: DFS от каждой 'O' на границе поля — помечаем безопасные ячейки '#', потом захватываем остальные 'O' → 'X' и восстанавливаем '#'.
 * - Инсайт: любая 'O', не соединённая с границей, обходима из границы, значит её трогать не нужно.
 * - Сложность: время O(m·n), память O(m·n) в худшем случае на стек DFS (без учёта поля).
 * - Técnica известная (flood fill / граница-пометка), ничего не подглядывал.
 */
