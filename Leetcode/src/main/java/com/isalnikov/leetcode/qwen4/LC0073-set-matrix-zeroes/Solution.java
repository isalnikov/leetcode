/*
 * Alternative solution by qwen4-multilingual (LeetCode 73. set-matrix-zeroes).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a27a209ffenf4Jumur0JA18q (LC73 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public void setZeroes(int[][] matrix) {
        // Задача 73: если элемент равен 0, обнулить всю его строку и столбец, на месте.
        // Идея: первую строку и первый столбец используем как маркеры:
        // matrix[0][j] == 0 означает «обнулить столбец j»,
        // matrix[i][0] == 0 означает «обнулить строку i».
        // Так как обнуление маркеров мешает чтению, отдельно храним
        // флаги «есть ли ноль в первой строке / первом столбце».
        int m = matrix.length, n = matrix[0].length;
        boolean firstRowHasZero = false;
        boolean firstColHasZero = false;

        // Проверяем первую строку
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                firstRowHasZero = true;
                break;
            }
        }
        // Проверяем первый столбец
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstColHasZero = true;
                break;
            }
        }

        // Проходим остальную матрицу и помечаем маркеры
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // Обнуляем ячейки по маркерам (кроме первой строки/столбца)
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Применяем маркеры первой строки и первого столбца в самом конце
        if (firstRowHasZero) {
            for (int j = 0; j < n; j++) matrix[0][j] = 0;
        }
        if (firstColHasZero) {
            for (int i = 0; i < m; i++) matrix[i][0] = 0;
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический приём O(1) памяти: маркеры — первая строка и первый столбец, плюс два флага для их собственного состояния.
 * - Сначала фиксируем, есть ли нули в первой строке/столбце, затем расставляем маркеры, затем обнуляем тело матрицы, в конце — первую строку/столбец.
 * - Сложность: время O(m·n), дополнительная память O(1).
 * - Известный эталонный подход к LeetCode 73, без подглядываний — решён самостоятельно.
 */
