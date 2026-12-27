/*
 * Alternative solution by qwen4-multilingual (LeetCode 200. number-of-islands).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77627b83ffeilGWx2yKKX2MaZ (LC200 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 200: "Number of Islands" — подсчёт островов в 2D-сетке из '1' (суша) и '0' (вода).
    // Остров — группа '1', связанных по горизонтали/вертикали.
    //
    // Идея (flood fill): обходим все клетки. Натыкаясь на '1', увеличиваем счётчик
    // и «затапливаем» весь остров (рекурсивный DFS), помечая клетки как '0',
    // чтобы не посчитать тот же остров дважды.
    //
    // Сложность: время O(m*n) — каждая клетка посещается не более одного раза;
    // память O(m*n) в худшем случае (глубина рекурсии DFS).
    public int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }

    // Рекурсивное «затапливание» острова: помечаем текущую клетку и всех соседей по 4 направлениям.
    private void dfs(char[][] grid, int i, int j) {
        // Выход за границы или клетка уже «вода» — возвращаемся.
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') {
            return;
        }
        grid[i][j] = '0'; // «топим» клетку, чтобы не обработать повторно
        dfs(grid, i + 1, j);
        dfs(grid, i - 1, j);
        dfs(grid, i, j + 1);
        dfs(grid, i, j - 1);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический flood fill через рекурсивный DFS: для каждой найденной '1' инкрементируем счётчик и затапливаем весь связный остров, помечая клетки как '0'. Время — O(m·n), память — O(m·n) на глубину стека рекурсии. Метод известный (стандартная задача на обход сетки), ничего не подглядывал — типовой шаблон с проверкой границ и затоплением на месте.
 */
