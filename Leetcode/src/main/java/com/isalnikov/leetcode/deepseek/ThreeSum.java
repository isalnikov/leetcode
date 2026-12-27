/**
 * LeetCode 15 — 3Sum (Medium).
 * https://leetcode.com/problems/3sum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны — sort + two pointers).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

    /**
     * Задача: вернуть все уникальные тройки с суммой 0 (индексы различны, без дублей).
     *
     * Инсайт (O(n^2)): сортируем массив; фиксируем первый элемент i; для оставшейся
     * части ищем пару с суммой -nums[i] двумя указателями (l,r). Дубликаты пропускаем
     * на всех трёх позициях (i, l, r), поэтому в ответе нет повторов.
     *
     * Время O(n^2), дополнительная память O(1) (без учёта сортировки и результата).
     */
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            if (nums[i] > 0) break;                            // минимум > 0 — сумма не станет 0
            if (i > 0 && nums[i] == nums[i - 1]) continue;     // пропуск дубликата i
            int l = i + 1, r = n - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    while (l < r && nums[l] == nums[l + 1]) l++; // пропуск дубликатов
                    while (l < r && nums[r] == nums[r - 1]) r--;
                    l++; r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        return res;
    }
}
