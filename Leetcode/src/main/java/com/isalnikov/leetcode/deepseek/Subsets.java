/**
 * LeetCode 78 — Subsets (Medium).
 * https://leetcode.com/problems/subsets/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class Subsets {

    /**
     * Задача: все подмножества (булеан) массива различных чисел.
     *
     * Инсайт (битмаски): каждой маске 0..2^n-1 соответствует подмножество —
     * включаем nums[i], если установлен бит i.
     *
     * Время O(n * 2^n), память O(n) (без учёта вывода).
     */
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length, total = 1 << n;
        List<List<Integer>> res = new ArrayList<>(total);
        for (int mask = 0; mask < total; mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int i = 0; i < n; i++) if ((mask & (1 << i)) != 0) subset.add(nums[i]);
            res.add(subset);
        }
        return res;
    }
}
