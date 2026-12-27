/*
 * Alternative solution by qwen4-multilingual (LeetCode 48. rotate-image).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a64e433ffe5q0linwnt2YGh4 (LC48 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: повернуть матрицу n x n на 90° по часовой стрелке НА МЕСТЕ (без копии матрицы).
    // Идея: поворот = транспонирование + переворот каждой строки.
    //       Транспонирование меняет строки и столбцы местами (matrix[i][j] <-> matrix[j][i]),
    //       затем реверс строк «доворачивает» элементы на 90° по часовой.
    //       Симметрично: при транспонировании меняем только пары i < j, чтобы не отменять swap'ы.
    // Сложность: время O(n^2), память O(1).
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // 1. Транспонирование: верхний треуголник меняем с нижним.
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = tmp;
            }
        }
        // 2. Реверс каждой строки.
        for (int i = 0; i < n; i++) {
            for (int l = 0, r = n - 1; l < r; l++, r--) {
                int tmp = matrix[i][l];
                matrix[i][l] = matrix[i][r];
                matrix[i][r] = tmp;
            }
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: транспонирование (swap `matrix[i][j]` ↔ `matrix[j][i]` для `i < j`) + реверс каждой строки — классический приём для поворота матрицы на 90°.
 * - Проверка: `[[1,2,3],[4,5,6],[7,8,9]]` → после транспонирования `[[1,4,7],[2,5,8],[3,6,9]]` → после реверса `[[7,4,1],[8,5,2],[9,6,3]]` ✓
 * - Сложность: время O(n²), дополнительная память O(1) — поворот строго на месте.
 * - Метод известный, подсказок не подглядывал; это стандартное «эталонное» решение задачи.
 */
