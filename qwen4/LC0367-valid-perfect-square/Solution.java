/*
 * Alternative solution by qwen4-multilingual (LeetCode 367. valid-perfect-square).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56cfd339ffe3vVeGgNvPU7M4b (LC367 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public boolean isPerfectSquare(int num) {
        // Задача: определить, является ли число полным квадратом (num = x*x),
        // без использования sqrt.
        //
        // Идея: бинарный поиск по x в диапазоне [1, num].
        // Функция f(x) = x*x монотонно возрастает, поэтому можно искать x.
        // Важно: mid*mid может превысить int (num до 2^31-1),
        // поэтому mid и квадрат считаем в long — иначе переполнение.
        //
        // Сложность: время O(log n), память O(1).
        long l = 1, r = num;
        while (l <= r) {
            long mid = l + (r - l) / 2;
            long sq = mid * mid;
            if (sq == num) return true;
            else if (sq < num) l = mid + 1;
            else r = mid - 1;
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: классический бинарный поиск по кандидатy x в [1, num], сравнивая x² с num.
 * - Все арифметика с квадратом ведётся в `long`, чтобы избежать переполнения при num до 2^31−1.
 * - Сложность: время O(log n), память O(1).
 * - Teknikи — известный приём (бинарный поиск / «binary search on answer»), без подглядывания; код написан самостоятельно.
 */
