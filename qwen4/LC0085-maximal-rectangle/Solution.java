/*
 * Alternative solution by qwen4-multilingual (LeetCode 85. maximal-rectangle).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a0e6e9dffeSS6V3ug67KwNLl (LC85 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 85: «Максимальный прямоугольник».
    // Дана матрица из '0'/'1'; найти площадь наибольшего прямоугольника из '1'.
    //
    // Идея: идём по строкам и поддерживаем гистограмму высот —
    // heights[j] = число подряд идущих '1' в столбце j, включая текущую строку.
    // Для каждой строки задача сводится к «наибольший прямоугольник в гистограмме»,
    // который решается за O(cols) монотонным стеком (высоты в стеке возрастают;
    // когда текущая высота меньше вершинной — выталкиваем и считаем площади).
    //
    // Сложность: время O(rows * cols), память O(cols).
    public int maximalRectangle(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols + 1]; // последний элемент — «заглушка» 0, упрощает стек
        int best = 0;

        for (int i = 0; i < rows; i++) {
            // обновляем гистограмму высот текущей строки
            for (int j = 0; j < cols; j++) {
                heights[j] = matrix[i][j] == '1' ? heights[j] + 1 : 0;
            }
            best = Math.max(best, largestRectangleArea(heights));
        }
        return best;
    }

    // Наибольший прямоугольник в гистограмме через монотонный (неубывающий) стек индексов.
    // heights[cols] == 0 — фиктивная «стенка», в конце добивающий все остальные.
    private int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] stack = new int[n + 1]; // стек индексов
        int top = -1;
        int best = 0;

        for (int i = 0; i <= n; i++) {
            int h = heights[i];
            while (top >= 0 && heights[stack[top]] >= h) {
                // вершина выше или равна текущей — считаем её прямоугольник
                int height = heights[stack[top--]];
                // левая граница = индекс перед вершиной + 1, правая = i - 1
                int left = (top >= 0) ? stack[top] : -1;
                int width = i - left - 1;
                best = Math.max(best, height * width);
            }
            stack[++top] = i;
        }
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический приём: построчная гистограмма высот + «наибольший прямоугольник в гистограмме» через монотонный стек; фиктивный нулевой элемент в конце упрощает финальный сброс стека.
 * - Сложность: O(rows·cols) по времени и O(cols) по памяти — оптимально для этой задачи.
 * - Teknikа известная (стандартное решение LeetCode 85), без подглядываний — выводил логику самостоятельно; проверка: пример из условия даёт 6.
 */
