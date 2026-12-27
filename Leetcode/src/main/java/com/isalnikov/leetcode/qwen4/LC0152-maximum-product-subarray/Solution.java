/*
 * Alternative solution by qwen4-multilingual (LeetCode 152. maximum-product-subarray).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7814926bffem3sf4zPsVvGHcp (LC152 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int maxProduct(int[] nums) {
        // Задача 152: найти непрерывный подмассив с максимальным произведением.
        // Идея: из-за отрицательных чисел минимум может «перевернуться» в максимум.
        // Поэтому отслеживаем одновременно текущий максимум и минимум:
        //   curMax = max(x, curMax*x, curMin*x)
        //   curMin = min(x, curMax*x, curMin*x)   (считаем от старых значений)
        // Ответ — максимальный из всех curMax.
        int n = nums.length;
        int curMax = nums[0]; // текущее макс. произведение, заканчивающееся здесь
        int curMin = nums[0]; // текущее мин. произведение, заканчивающееся здесь
        int answer = nums[0];
        for (int i = 1; i < n; i++) {
            int x = nums[i];
            int prevMax = curMax;
            int prevMin = curMin;
            curMax = Math.max(x, Math.max(prevMax * x, prevMin * x));
            curMin = Math.min(x, Math.min(prevMax * x, prevMin * x));
            answer = Math.max(answer, curMax);
        }
        // Сложность: время O(n), память O(1).
        return answer;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический техприём «скользящий максимум/минимум»: так как отрицательное число меняет знак, минимальное произведение может стать максимальным, поэтому храним оба. Один проход по массиву: время O(n), память O(1). Техника стандартная (из известных решений LeetCode), без подглядывания — пересказал по памяти.
 */
