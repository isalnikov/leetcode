/**
 * LeetCode 90 — Subsets II (Medium).
 * https://leetcode.com/problems/subsets-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsII {

    /**
     * Задача: все уникальные подмножества массива с возможными дубликатами.
     *
     * Инсайт: сортировка ставит дубликаты рядом; в бэктрекинге на каждом уровне
     * берём только первого представителя значения (пропуск i>start && nums[i]==nums[i-1]).
     *
     * Время O(2^n * n), память O(n).
     */
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int[] nums, int start, List<Integer> cur, List<List<Integer>> res) {
        res.add(new ArrayList<>(cur));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue;
            cur.add(nums[i]);
            backtrack(nums, i + 1, cur, res);
            cur.remove(cur.size() - 1);
        }
    }
}
