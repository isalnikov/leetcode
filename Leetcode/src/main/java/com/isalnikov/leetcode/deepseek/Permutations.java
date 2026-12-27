/**
 * LeetCode 46 — Permutations (Medium).
 * https://leetcode.com/problems/permutations/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class Permutations {

    /**
     * Задача: все перестановки массива различных чисел.
     *
     * Инсайт: бэктрекинг с массивом used[] — выбираем неиспользованный элемент,
     * рекурсируем, при длине n фиксируем копию пути, затем откат.
     *
     * Время O(n! * n), дополнительная память O(n).
     */
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> path, List<List<Integer>> result) {
        if (path.size() == nums.length) { result.add(new ArrayList<>(path)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            backtrack(nums, used, path, result);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
