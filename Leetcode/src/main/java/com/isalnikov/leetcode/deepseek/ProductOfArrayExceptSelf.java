/**
 * LeetCode 238 — Product of Array Except Self (Medium).
 * https://leetcode.com/problems/product-of-array-except-self/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ProductOfArrayExceptSelf {

    /**
     * Задача: answer[i] = произведение всех nums[j] при j != i (без деления).
     *
     * Инсайт (префиксы × суффиксы): первый проход — префиксные произведения,
     * второй справа налево — домножение на бегущий суффикс.
     *
     * Время O(n), память O(1) сверх выхода.
     */
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        answer[0] = 1;
        for (int i = 1; i < n; i++) answer[i] = answer[i - 1] * nums[i - 1];
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] = answer[i] * suffix;
            suffix *= nums[i];
        }
        return answer;
    }
}
