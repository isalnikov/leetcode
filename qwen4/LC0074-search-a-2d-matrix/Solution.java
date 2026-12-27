/*
 * Alternative solution by qwen4-multilingual (LeetCode 74. search-a-2d-matrix).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a258cadffeUIZHyGz9jWzHmS (LC74 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 74: поиск в отсортированной 2D-матрице.
    // Каждая строка отсортирована, и первое число строки больше
    // последнего числа предыдущей строки => если «схлопнуть»
    // матрицу в один отсортированный массив, элемент (i, j)
    // стоит на индексе i * n + j.
    // Идея: обычный бинарный поиск по индексам 0..m*n-1,
    // восстанавливая координаты как row = mid / n, col = mid % n.
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        if (m == 0 || matrix[0].length == 0) return false;
        int n = matrix[0].length;

        int lo = 0, hi = m * n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2; // без переполнения
            int val = matrix[mid / n][mid % n];
            if (val == target) return true;
            if (val < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: матрица рассматривается как один отсортированный массив длины m·n; элемент (i, j) имеет индекс i·n + j.
 * - Классический бинарный поиск по этому индексу, координаты восстанавливаются делением и остатком — известная техника, без подглядываний.
 * - Сложность: время O(log(m·n)), память O(1).
 * - Граничные случаи (пустая матрица) обработаны; переполнение при вычислении mid исключено.
 */
