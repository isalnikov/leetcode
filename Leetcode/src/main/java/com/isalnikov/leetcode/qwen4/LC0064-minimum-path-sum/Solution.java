/*
 * Alternative solution by qwen4-multilingual (LeetCode 64. minimum-path-sum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a36bfddffeppq6nJqHd8UG3k (LC64 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // 64. Minimum Path Sum: дана сетка m x n из неотрицательных чисел.
    // Нужно найти путь из левого верхнего угла в правый нижний
    // (только вправо и вниз) с минимальной суммой и вернуть эту сумму.
    public int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        // Идея: dp[j] — минимальная сумма пути из (0,0) в (i,j).
        // Переход: dp[j] = grid[i][j] + min(dp[j] (сверху), dp[j-1] (слева)).
        // Прошлый столбец хранится в dp[j-1], текущий сверху — в dp[j] до обновления,
        // поэтому отдельная матрица не нужна: O(n) памяти.
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        // Первая строка: путь только вправо.
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j - 1] + grid[0][j];
        }
        for (int i = 1; i < m; i++) {
            // Первый столбец: путь только вниз.
            dp[0] += grid[i][0];
            for (int j = 1; j < n; j++) {
                // min сверху (старое dp[j]) и слева (dp[j-1]).
                dp[j] = grid[i][j] + Math.min(dp[j], dp[j - 1]);
            }
        }
        return dp[n - 1];
    }
    // Сложность: время O(m*n), память O(n).
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классическая задача на DP в сетке: каждая клетка = её значение + минимум из лучших путей сверху и слева.
 * - Использована стандартная техника сжатия матрицы dp до одного массива (предыдущая строка), с аккуратной обработкой первой строки и первого столбца.
 * - Сложность: время O(m·n), память O(n) — оптимально для входных данных.
 * - Приёмы — стандартные из учебников/LeetCode, без подглядывания; реализация своя.
 */
