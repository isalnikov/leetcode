/**
 * LeetCode 228 — Summary Ranges (Medium).
 * https://leetcode.com/problems/summary-ranges/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class SummaryRanges {

    /**
     * Задача: минимальный список диапазонов покрытых чисел ("n" или "a->b").
     *
     * Инсайт (track start): при разрыве последовательности закрываем диапазон;
     * сравнение разности через long (защита от переполнения на границе).
     *
     * Время O(n), память O(1).
     */
    public List<String> summaryRanges(int[] nums) {
        List<String> res = new ArrayList<>();
        int n = nums.length;
        if (n == 0) return res;
        int start = nums[0];
        for (int i = 1; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] != 1L) {
                res.add(range(start, nums[i - 1]));
                start = nums[i];
            }
        }
        res.add(range(start, nums[n - 1]));
        return res;
    }

    private String range(int a, int b) {
        return (a == b) ? Integer.toString(a) : a + "->" + b;
    }
}
