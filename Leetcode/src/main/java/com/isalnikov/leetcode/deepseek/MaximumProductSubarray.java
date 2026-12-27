/**
 * LeetCode 152 — Maximum Product Subarray (Medium).
 * https://leetcode.com/problems/maximum-product-subarray/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MaximumProductSubarray {

    /**
     * Задача: непрерывный подмассив с максимальным произведением.
     *
     * Инсайт: ведём curMax и curMin (минимум может стать максимумом при умножении
     * на отрицательное); ответ — максимум всех curMax.
     *
     * Время O(n), память O(1).
     */
    public int maxProduct(int[] nums) {
        int curMax = nums[0], curMin = nums[0], answer = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            int prevMax = curMax, prevMin = curMin;
            curMax = Math.max(x, Math.max(prevMax * x, prevMin * x));
            curMin = Math.min(x, Math.min(prevMax * x, prevMin * x));
            answer = Math.max(answer, curMax);
        }
        return answer;
    }
}
