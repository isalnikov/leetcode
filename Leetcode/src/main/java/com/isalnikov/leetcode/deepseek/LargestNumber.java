/**
 * LeetCode 179 — Largest Number (Medium).
 * https://leetcode.com/problems/largest-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class LargestNumber {

    /**
     * Задача: максимальное число из конкатенации чисел.
     *
     * Инсайт (компаратор): сортировка строк по (b+a).compareTo(a+b); если результат
     * начинается с '0' (все нули) → "0".
     *
     * Время O(n log n · L), память O(n).
     */
    public String largestNumber(int[] nums) {
        String[] s = new String[nums.length];
        for (int i = 0; i < nums.length; i++) s[i] = String.valueOf(nums[i]);
        Arrays.sort(s, (a, b) -> (b + a).compareTo(a + b));
        StringBuilder sb = new StringBuilder();
        for (String x : s) sb.append(x);
        return sb.charAt(0) == '0' ? "0" : sb.toString();
    }
}
