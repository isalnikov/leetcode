/*
 * Alternative solution by qwen4-multilingual (LeetCode 263. ugly-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7676ad73ffeMyPfysqtcaYNV6 (LC263 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 263: "Число некрасивое/неугодное" (Ugly Number).
    // Некрасивое число — положительное целое, простые делители
    // которого только 2, 3 и 5. По определению 1 — некрасивое.
    //
    // Идея: полностью делим n на 2, 3 и 5, пока делится.
    // Если после этого осталось 1 — все простые делители были
    // из {2, 3, 5}, значит число некрасивое; иначе остался
    // простой делитель вне множества — не некрасивое.
    // n <= 0 не подходит по условию (нужно положительное).
    public boolean isUgly(int n) {
        if (n <= 0) return false;
        for (int d : new int[]{2, 3, 5}) {
            while (n % d == 0) n /= d;
        }
        // Комплексность: O(log n) по количеству делений,
        // O(1) по памяти.
        return n == 1;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическое деление-на-2-3-5 — после полного деления на эти простые n==1 ⇔ число некрасивое.
 * Комплексность: время O(log n), память O(1).
 * Проверил края: n≤0 → false; 1 → сразу true (циклы не выполняются).
 * Никаких подглядываний — стандартный, широко известный приём для этой задачи.
 */
