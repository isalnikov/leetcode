/*
 * Alternative solution by qwen4-multilingual (LeetCode 50. powx-n).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d769ba554ffeIV3Pxutjwj4Onf (LC50 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: вычислить x^n (LeetCode 50, Pow(x, n)).
    // Идея: быстрое возведение в степень (двоичное).
    // x^n = (x^(n/2))^2 * x^(n%2) — повторное возведение в квадрат
    // уменьшает задачу вдвое за каждый шаг: O(log n) вместо O(n).
    // ВАЖНО: n может быть Integer.MIN_VALUE; -n переполняется в int,
    // поэтому приводим к long ДО отрицания.
    public double myPow(double x, int n) {
        long N = n;          // сначала приведение к long (критично для MIN_VALUE)
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        double result = 1;
        while (N > 0) {
            if (N % 2 == 1) {
                result *= x; // текущий бит степени установлен — умножаем
            }
            x *= x;          // следующий бит — следующий квадрат
            N /= 2;
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: быстрое возведение в степень по битам (двоичное разложение показателя).
 * Сложность: время O(log n), память O(1).
 * Ключевая деталь: `long N = n` до отрицания, иначе `-(Integer.MIN_VALUE)` переполнится и останется отрицательным.
 * Техника известная (стандартная), без подглядываний; переполнение `double` в задаче считается корректным поведением.
 */
