/*
 * Alternative solution by qwen4-multilingual (LeetCode 84. largest-rectangle-in-histogram).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a100bc7ffex9ywELltTHs9oz (LC84 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int largestRectangleArea(int[] heights) {
        // Задача: найти максимальную площадь прямоугольника в гистограмме.
        // Идея: монотонный стек индексов с возрастанием высот.
        // Когда встречаем бар ниже вершины стека — «высота» вершины больше не
        // может расширяться, попаем её и считаем площадь:
        // высота * (i - стек.top() - 1) — последняя — левая граница.
        // В конце досылаем фиктивный бар 0, чтобы опустошить стек.
        int n = heights.length;
        int[] stack = new int[n + 1]; // стек индексов, O(n) памяти
        int top = -1;
        int best = 0;
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? 0 : heights[i]; // сентинель 0 в конце
            while (top >= 0 && heights[stack[top]] >= cur) {
                int h = heights[stack[top--]];          // высота папаемого бара
                int left = (top >= 0) ? stack[top] : -1; // левая граница
                best = Math.max(best, h * (i - left - 1));
            }
            stack[++top] = i;
        }
        // Сложность: время O(n) (каждый индекс пуш/поп один раз), память O(n).
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический метод монотонного стека (known technique, не подглядывал — стандартная задача). For each bar, we keep indices with increasing heights in the stack; when a lower bar arrives, we pop and compute the maximal rectangle bounded by the popped height. Complexity: time O(n), memory O(n). The stack is a raw `int[]` array rather than `Deque<Integer>` for speed.
 */
