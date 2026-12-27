/*
 * Alternative solution by qwen4-multilingual (LeetCode 54. spiral-matrix).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a45ea09ffeUHEPfpr21e2MKJ (LC54 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        // Задача 54: «Спиральная матрица» — вернуть элементы m x n матрицы
        // по спирали (по часовой, начиная с левого верхнего угла).
        //
        // Идея: четыре границы (top, bottom, left, right). Проходим текущий
        // периметр слоя, после каждой стороны сдвигаем соответствующую
        // границу навстречу друг другу — так слои «съедаются» как матрёшка.
        // Спуск ограничен минимальной из сторон, поэтому зацикливания нет.
        List<Integer> res = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return res;

        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // Верхняя строка: слева направо, топ опускаем
            for (int j = left; j <= right; j++) res.add(matrix[top][j]);
            top++;

            // Правый столбец: сверху вниз, правая граница подвигаем
            for (int i = top; i <= bottom; i++) res.add(matrix[i][right]);
            right--;

            // Нижняя строка: справа налево (проверяем, что строка ещё есть)
            if (top <= bottom) {
                for (int j = right; j >= left; j--) res.add(matrix[bottom][j]);
                bottom--;
            }

            // Левый столбец: снизу вверх (проверяем, что столбец ещё есть)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) res.add(matrix[i][left]);
                left++;
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический приём «четыре границы»: обходим периметр и сужаем top/bottom/left/right после каждой стороны.
 * - Сложность: время O(m·n) — каждый элемент посещается ровно один раз; память O(1) дополнительной (кроме выхода).
 * - Использована известная стандартная техника для задачи LeetCode 54, без подглядываний.
 * - Условия `if (top <= bottom)` и `if (left <= right)` страхуют от дублей при нечётном последнем слое (одиночная строка/столбец).
 */
