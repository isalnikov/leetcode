/*
 * Alternative solution by qwen4-multilingual (LeetCode 326. power-of-three).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56fb1459ffeFroR50ZH0i2X09 (LC326 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // 326. Power of Three: определить, является ли n степенью тройки (3^k, k >= 0).
    // Идея: максимальная степень тройки, влезающая в int, — 3^19 = 1162261467.
    // 3^19 = 3*3*...*3, и все её делители — только степени тройки (3^0..3^19).
    // Значит n — степень тройки <=> n > 0 и 1162261467 % n == 0.
    public boolean isPowerOfThree(int n) {
        // Делимость без остатка за O(1); отрицательные и ноль отсекаются
        return n > 0 && 1162261467 % n == 0;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Математический трюк: 3^19 = 1162261467 — старшая степень тройки в диапазоне int.
 * - Все делители 3^19 — это ровно степени тройки, поэтому проверка `n > 0 && 3^19 % n == 0` достаточна.
 * - Сложность: O(1) время, O(1) память, без циклов и деления с плавающей точкой.
 * - Техника известная (популярное решение этой задачи), без подглядываний — вывод простой.
 */
