/*
 * Alternative solution by qwen4-multilingual (LeetCode 378. kth-smallest-element-in-a-sorted-matrix).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56c0d8a0ffeFPtJYDSIqS8Y3y (LC378 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        // Задача: найти k-й по величине (1-индексация) элемент в матрице n x n,
        // где каждая строка и каждый столбец отсортированы по возрастанию.
        //
        // Идея: бинарный поиск НЕ по индексам, а по ЗНАЧЕНИЮ.
        // Ответ заведомо лежит в диапазоне [matrix[0][0], matrix[n-1][n-1]]:
        // минимальный элемент — в левом верхнем углу, максимальный — в правом нижнем.
        // Для каждого mid считаем, сколько элементов <= mid;
        // если их >= k, ответ <= mid (сужаем справа), иначе ответ > mid.
        int n = matrix.length;
        int lo = matrix[0][0], hi = matrix[n - 1][n - 1];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // без переполнения
            if (countLessEqual(matrix, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo; // smallest value v: count(<= v) >= k
    }

    // Подсчёт элементов <= target за O(n) «лесенкой» из НИЖНЕГО ЛЕВОГО угла:
    // если matrix[i][j] <= target, то вся строка i до столбца j включительно
    // тоже <= target (строка отсортирована) => прибавляем (j+1) и шагаем вверх;
    // иначе шагаем вправо. Каждый элемент посещается ровно один раз.
    private int countLessEqual(int[][] matrix, int target) {
        int n = matrix.length;
        int count = 0;
        int i = n - 1, j = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] <= target) {
                count += j + 1;
                i--;
            } else {
                j++;
            }
        }
        return count;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: бинарный поиск по значению ответа + подсчёт числа элементов `<= mid` «лесенкой» из нижнего левого угла за O(n).
 * - Инсайт: если элемент в лесенке `<= target`, то весь префикс его строки `<= target` (строка отсортирована) — потому шаг вверх даёт `+j+1`; иначе шаг вправо.
 * - Сложность: время O(n · log(max−min)) ≈ O(n · 28) при значениях до 1e8, память O(1).
 * - Метод известный (стандартное решение LeetCode 378 без куч и без разбора диагоналей), без подглядываний; k=1 и 1x1 матрица обработаны автоматически.
 */
