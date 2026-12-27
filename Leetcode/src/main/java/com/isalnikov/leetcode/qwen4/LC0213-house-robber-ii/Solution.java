/*
 * Alternative solution by qwen4-multilingual (LeetCode 213. house-robber-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7715e6c6ffeIFgEGRElR5r0Z2 (LC213 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: дома стоят по КРУГУ, нельзя грабить двух соседних,
    // максимизировать сумму. Крайний приём: первый и последний дома
    // нельзя грабить одновременно, значит ответ — максимум из двух
    // классических линейных прогонов:
    //   1) дома [0 .. n-2] (берём первый, исключаем последний),
    //   2) дома [1 .. n-1] (берём последний, исключаем первый).
    // Для len == 1 грабим единственный дом.
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        return Math.max(robLinear(nums, 0, n - 2), robLinear(nums, 1, n - 1));
    }

    // Классический линейный DP за O(1) памяти:
    // prev2 — лучший улов до пред-предыдущего дома,
    // prev1 — лучший улов до предыдущего дома.
    // Сложность: O(n) по времени, O(1) по памяти.
    private int robLinear(int[] nums, int lo, int hi) {
        int prev2 = 0, prev1 = 0;
        for (int i = lo; i <= hi; i++) {
            int cur = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: сводим круг к двум линейным прогонам — либо без последнего дома, либо без первого — и для каждого применяем классический DP «грабитель» с пересчётом на месте (prev2, prev1).
 * Сложность: O(n) время, O(1) память.
 * Использована известная техника сворачивания кольца в два линейных запуска; без подглядывания в решения.
 */
