/*
 * Alternative solution by qwen4-multilingual (LeetCode 240. search-a-2d-matrix-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76df6384ffeiLojGClrtFyuDK (LC240 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 240: m x n матрица, каждая строка отсортирована слева-направо,
    // каждый столбец — сверху-вниз. Нужно найти target.
    //
    // Идея («ступеньки» из правого верхнего угла):
    // стартуем в (0, n-1). В текущей клетке:
    //   • значение == target  -> нашли;
    //   • значение > target   -> весь столбец ниже больше, сдвигаемся ВЛЕВО;
    //   • значение < target   -> вся строка слева меньше, спускаемся ВНИЗ.
    // Каждый шаг уходит либо строка, либо столбец — всего не более m + n шагов.
    //
    // Сложность: время O(m + n), память O(1).
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int row = 0;
        int col = n - 1; // правый верхний угол
        while (row < m && col >= 0) {
            int val = matrix[row][col];
            if (val == target) {
                return true;
            } else if (val > target) {
                col--; // слишком большое — идём влево
            } else {
                row++; // слишком маленькое — идём вниз
            }
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: поиск «ступеньками» из правого верхнего угла — на каждом шаге отбрасываем целую строку или столбец.
 * - Сложность: O(m + n) по времени, O(1) по памяти — оптимально для Conditions задачи.
 * - Метод известный (стандартный staircase search), без подглядывания; код компилируется как есть.
 */
