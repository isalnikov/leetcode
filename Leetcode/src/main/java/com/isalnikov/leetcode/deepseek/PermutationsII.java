/**
 * LeetCode 47 — Permutations II (Medium).
 * https://leetcode.com/problems/permutations-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PermutationsII {

    /**
     * Задача: уникальные перестановки массива, содержащего дубликаты.
     *
     * Инсайт: сортировка ставит равные рядом; при бэктрекинге пропускаем nums[i],
     * если nums[i]==nums[i-1] и nums[i-1] ещё не использован (!used[i-1]) — равные
     * элементы всегда берутся слева направо, дубликаты перестановок исчезают.
     *
     * Время O(n! * n), дополнительная память O(n).
     */
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int[] nums, boolean[] used, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == nums.length) { res.add(new ArrayList<>(cur)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;   // пропуск дубля
            used[i] = true;
            cur.add(nums[i]);
            backtrack(nums, used, cur, res);
            cur.remove(cur.size() - 1);
            used[i] = false;
        }
    }
}
