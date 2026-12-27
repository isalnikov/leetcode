/*
 * Alternative solution by qwen4-multilingual (LeetCode 329. longest-increasing-path-in-a-matrix).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56f56d6cffeYJ1fuHIhkna3hq (LC329 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Longest Increasing Path in a Matrix (LC 329, Hard).
    // Идея: DFS + мемоизация. Длина лучшего возрастающего пути из клетки (i,j)
    // вычисляется рекурсивно: 1 + max(длина пути из большего соседа).
    // Каждый клик вычисляется один раз — O(m*n) по клеткам * O(4) на соседей.
    // memo[i][j] = 0 означает "ещё не вычислено"; результат всегда >= 1.

    private int[][] matrix;
    private int[][] memo;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        this.matrix = matrix;
        int m = matrix.length, n = matrix[0].length;
        this.memo = new int[m][n];
        int best = 0;
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                best = Math.max(best, dfs(i, j));
        return best;
    }

    // Длина максимального строго возрастающего пути, начинающегося в (i,j).
    private int dfs(int i, int j) {
        if (memo[i][j] != 0) return memo[i][j]; // уже посчитано
        int res = 1; // сама клетка
        for (int[] d : DIRS) {
            int ni = i + d[0], nj = j + d[1];
            if (ni >= 0 && ni < matrix.length && nj >= 0 && nj < matrix[0].length
                    && matrix[ni][nj] > matrix[i][j]) {
                res = Math.max(res, 1 + dfs(ni, nj)); // идём только на строго большее
            }
        }
        memo[i][j] = res;
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: DFS + мемоизация — для каждой клетки считаем длину лучшего возрастающего пути, запоминая результат в `memo`.
 * - Строгость (`>`) гарантирует ацикличность, рекурсия завершается без посещённого флага.
 * - Сложность: время O(m·n), память O(m·n) на `memo` + стек рекурсии.
 * - Классическая известная техника для этой задачи, ничего не подглядывал — стандартный паттерн.
 */
