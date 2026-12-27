/**
 * LeetCode 18 — 4Sum (Medium).
 * https://leetcode.com/problems/4sum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FourSum {

    /**
     * Задача: вернуть все уникальные четвёрки с суммой target (индексы различны).
     *
     * Инсайт (O(n^3)): сортируем; двумя циклами фиксируем i и j, для остатка ищем
     * пару (l,r) двумя указателями. Пропускаем дубликаты на всех уровнях.
     * Суммы считаем в long: 4 * 1e9 превышает диапазон int.
     *
     * Время O(n^3), дополнительная память O(1) (без сортировки и ответа).
     */
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null || nums.length < 4) return res;
        Arrays.sort(nums);
        int n = nums.length;
        long t = target;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;          // дубликат i
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;  // дубликат j
                int l = j + 1, r = n - 1;
                while (l < r) {
                    long sum = (long) nums[i] + nums[j] + nums[l] + nums[r];
                    if (sum == t) {
                        res.add(Arrays.asList(nums[i], nums[j], nums[l], nums[r]));
                        int lv = nums[l], rv = nums[r];
                        while (l < r && nums[l] == lv) l++;         // дубликат l
                        while (l < r && nums[r] == rv) r--;         // дубликат r
                    } else if (sum < t) {
                        l++;
                    } else {
                        r--;
                    }
                }
            }
        }
        return res;
    }
}
