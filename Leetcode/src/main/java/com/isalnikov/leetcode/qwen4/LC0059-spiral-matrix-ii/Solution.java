/*
 * Alternative solution by qwen4-multilingual (LeetCode 59. spiral-matrix-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a3e6c5bffek05beNd7EYaVIS (LC59 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int[][] generateMatrix(int n) {
        // Задача: заполнить матрицу n x n числами 1..n^2 по спирали (по часовой).
        // Идея: четыре границы (top/bottom/left/right); идём по кругу,
        // после заполнения каждой стороны соответствующая граница сдвигается inward.
        int[][] res = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1;
        int val = 1;
        while (val <= n * n) {
            // строка сверху слева направо
            for (int j = left; j <= right; j++) res[top][j] = val++;
            top++;
            // столбец справа сверху вниз
            for (int i = top; i <= bottom; i++) res[i][right] = val++;
            right--;
            // строка снизу справа налево (если строка ещё актуальна)
            if (top <= bottom) {
                for (int j = right; j >= left; j--) res[bottom][j] = val++;
                bottom--;
            }
            // столбец слева снизу вверх (если столбец ещё актуален)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) res[i][left] = val++;
                left++;
            }
        }
        return res;
        // Сложность: время O(n^2), память O(1) без учёта результата.
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический обход спирали через четыре сужающиеся границы (top/bottom/left/right) — известная техника.
 * Каждый раз заполняем одну сторону и сдвигаем границу; проверки `top <= bottom` и `left <= right` обрабатывают центр чётной матрицы.
 * Время — O(n²), дополнительная память — O(1).
 * Ничего не подглядывал, решение стандартное.
 */
