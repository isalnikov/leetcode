/*
 * Alternative solution by qwen4-multilingual (LeetCode 202. happy-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7734ce1effeMsvfnY6J8LmlV3 (LC202 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 202: «Счастливое число».
    // n — счастливое, если при повторении суммы квадратов цифр доходит до 1.
    // Идея: последовательность либо доходит до 1, либо зацикливается
    // (значений мало, шаг детерминирован) => ищем цикл методом Черева-Флойда:
    // «медленный» шаг (1 цифра за итерацию) и «быстрый» (2 шага) встретятся в цикле.
    // Сложность: O(log n) по числу шагов, O(1) памяти.
    public boolean isHappy(int n) {
        int slow = n, fast = sumOfSquares(n);
        while (fast != 1 && slow != fast) {
            slow = sumOfSquares(slow);
            fast = sumOfSquares(sumOfSquares(fast));
        }
        return fast == 1;
    }

    // Вспомогательная: сумма квадратов цифр числа.
    private int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }
        return sum;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классическая задача на детектор цикла — использовал алгоритм Флойда («черепаха и заяц») с O(1) памяти, без HashSet. Вспомогательный метод суммирует квадраты цифр за O(log n) (число цифр), общее число итераций линейно от роста значений, память константна. Приём стандартный, без подглядываний — типичный паттерн «цикл в последовательности».
 */
