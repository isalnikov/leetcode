/*
 * Alternative solution by qwen4-multilingual (LeetCode 69. sqrtx).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a2e32b4ffeGiEkvB75XZSM2H (LC69 solve qwen4 retry).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int mySqrt(int x) {
        // Задача: вернуть floor(sqrt(x)) для x в [0, 2^31 - 1], без sqrt/pow.
        // Идея: ответ монотонен — ищем наибольшее mid, при котором mid*mid <= x.
        // Бинарный поиск по ответу в диапазоне [0, x] (при x>1 ответ не превышает x/2+1).
        // Переполнение: x <= 2^31-1, поэтому mid*mid берём в long, иначе умрёт при возведении в квадрат.
        if (x < 2) return x; // 0 -> 0, 1 -> 1

        int lo = 1, hi = x / 2, ans = 1; // hi можно брать x/2, т.к. для x >= 2 корень <= x/2
        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2; // от этого тоже защищаемся от переполнения суммы
            long sq = mid * mid;           // long, чтобы mid*mid не переполнил int
            if (sq == x) return (int) mid; // точный корень
            if (sq < x) {
                ans = (int) mid; // кандидат: корень больше mid, но mid пока подходит
                lo = (int) mid + 1;
            } else {
                hi = (int) mid - 1;
            }
        }
        // Сложность: O(log x) по времени, O(1) по памяти.
        return ans;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический бинарный поиск по ответу: ищем максимум `mid` с `mid*mid <= x`, `ans` — лучший найденный кандидат.
 * - Переполнение обработано: `mid` и квадрат считаются в `long`, сумма `lo + (hi-lo)/2` — тоже безопасно.
 * - Границы: `hi = x/2` (для `x >= 2`), малые случаи `0,1` — отдельной веткой.
 * - Сложность: O(log x) время, O(1) память.
 * - Метод известный (стандартный bsearch на ответе), ничего не подглядывал — пишу с нуля.
 */
