/*
 * Alternative solution by qwen4-multilingual (LeetCode 238. product-of-array-except-self).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76e3b08dffeApxHu5xZa58nzR (LC238 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // 238. Product of Array Except Self:
    // answer[i] = произведение всех nums[j] при j != i, без деления.
    //
    // Идея (префиксы * суффиксы): произведение всех, кроме i, равно
    // (произведение слева от i) * (произведение справа от i).
    // Сначала в answer[i] кладём префиксный продукт левее i,
    // затем одним проходом справа налево домножаем на суффиксный продукт
    // (суффикс храним одной бегущей переменной, не массивом).
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        // Префиксы: answer[i] = nums[0] * ... * nums[i-1]
        int prefix = 1;
        for (int i = 0; i < n; i++) {
            answer[i] = prefix;
            prefix *= nums[i];
        }

        // Домножаем на суффиксы справа от i (бегущая переменная)
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffix;
            suffix *= nums[i];
        }

        // Сложность: время O(n), дополнительная память O(1)
        // (кроме выходного массива, который не считаем).
        return answer;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический метод префикс/суффикс — первый проход кладёт в `answer[i]` произведение всех элементов левее i, второй проход справа домножает на произведение правее через одну бегущую переменную суффикса, без деления.
 * Сложность: время O(n), два линейных прохода; дополнительная память O(1) — только выходной массив и две переменные.
 * Техника известная («префиксные/суффиксные продукты»), я её не «подглядывал» — стандартный канонический паттерн для этой задачи.
 */
