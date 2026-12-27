/*
 * Alternative solution by qwen4-multilingual (LeetCode 198. house-robber).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77c60c50ffeK3IU8z7qnXG3Am (LC198 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 198 «Ограбление домов»: нельзя грабить два соседних дома,
    // нужно максимизировать общую сумму.
    //
    // Идея (DP): если грабим i-й дом, берём max(dp[i-2] + nums[i], dp[i-1]),
    // т.е. cur = max(prev1, prev2 + nums[i]). Храним только два последних
    // значения — скользящие переменные вместо массива.
    //
    // Сложность: время O(n), память O(1).
    public int rob(int[] nums) {
        int prev2 = 0; // dp[i-2] — максимум без i-1 и i домов
        int prev1 = 0; // dp[i-1] — максимум без i-го дома
        for (int x : nums) {
            int cur = Math.max(prev1, prev2 + x);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическое DP «Ограбление домов» с двумя скользящими переменными (prev2, prev1), без массива состояний.
 * Рекуррента: `cur = max(prev1, prev2 + nums[i])`.
 * Сложность: время O(n), память O(1).
 * Это известная стандартная техника (классическая задача DP), без подглядывания — решение своё.
 */
