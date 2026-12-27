/*
 * Alternative solution by qwen4-multilingual (LeetCode 221. maximal-square).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7704dd83ffeK4ALuF3Jp07Rnj (LC221 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: найти площадь наибольшего квадрата, состоящего только из '1' (LeetCode 221).
    // Идея ДП: dp[i][j] — сторона наибольшего квадрата с нижним правым углом в (i, j).
    // Если клетка '1', то квадрат достраивается:
    //   dp[i][j] = min(dp[i-1][j], dp[i][j-1], dp[i-1][j-1]) + 1,
    // т.к. квадрат существует, лишь пока три его «соседних» подквадрата достаточны.
    // Иначе dp[i][j] = 0. Отслеживаем максимум сторон, ответ = maxSide^2.
    // Сложность: время O(m*n), память O(m*n) (можно сжать до O(n), оставив две строки).
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[] dp = new int[n + 1]; // сжатая память: предыдущая и текущая строки объединены
        int maxSide = 0;
        for (int i = 1; i <= m; i++) {
            int prev = 0; // dp[i-1][j-1] — верхний левый сосед
            for (int j = 1; j <= n; j++) {
                int tmp = dp[j]; // сохраняем dp[i-1][j] до перезаписи
                if (matrix[i - 1][j - 1] == '1') {
                    dp[j] = Math.min(Math.min(dp[j], dp[j - 1]), prev) + 1;
                    maxSide = Math.max(maxSide, dp[j]);
                } else {
                    dp[j] = 0;
                }
                prev = tmp;
            }
        }
        return maxSide * maxSide;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):** Классический DP по матрице: `dp[i][j]` — сторона максимального квадрата с правым нижним углом в `(i,j)`, рекуррента через `min` трёх соседей + 1. Память сжата до одной строки `O(n)`, время `O(m*n)`. Это известная стандартная техника (классическая задача на DP, ничего не подглядывал).
 */
