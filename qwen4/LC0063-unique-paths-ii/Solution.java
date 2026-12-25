/*
 * Alternative solution by qwen4-multilingual (LeetCode 63. unique-paths-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a389070ffenpdy6dQeCiFRYI (LC63 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        // Задача: посчитать число уникальных путей из левого верхнего
        // угла в правый нижний, двигаясь только вправо/вниз, обходя
        // препятствия (1 = препятствие, 0 = свободно).
        //
        // Идея (1D DP): dp[j] — число путей в клетку текущей строки,
        // столбец j. Преход: если клетка — препятствие, dp[j] = 0,
        // иначе dp[j] += dp[j-1] (путь «снизу» уже лежит в dp[j],
        // путь «слева» — в dp[j-1] после обновления).
        // Инициализация: dp[0] = 1, но только если стартовая клетка
        // свободна; иначе сразу 0.
        //
        // Сложность: время O(m*n), память O(n).
        int n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = obstacleGrid[0][0] == 1 ? 0 : 1;
        for (int i = 0; i < obstacleGrid.length; i++) {
            for (int j = 0; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[j] = 0; // препятствие — путей сюда нет
                } else if (j > 0) {
                    dp[j] += dp[j - 1]; // слева + сверху (сверху уже в dp[j])
                }
            }
        }
        return dp[n - 1];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классическая задача на DP по сетке; здесь использован стандартный приём сжатия 2D-таблицы в 1D: обновляем `dp[j]` по строкам, где препятствие обнуляет клетку, а свободная клетка получает сумму «слева» и «сверху» (уже обновлённый `dp[j]`). Время — O(m·n), память — O(n). Методwell-известный (стандартное решение LeetCode 62/63), без подглядываний — выведен самостоятельно.
 */
