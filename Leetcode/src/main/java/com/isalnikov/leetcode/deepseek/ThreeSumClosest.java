/**
 * LeetCode 16 — 3Sum Closest (Medium).
 * https://leetcode.com/problems/3sum-closest/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class ThreeSumClosest {

    /**
     * Задача: найти сумму трёх чисел (разные индексы), ближайшую к target.
     *
     * Инсайт (O(n^2)): сортируем; фиксируем i, пару (l,r) двигаем по знаку
     * (sum - target): sum < target → сдвигаем l вправо, sum > target → сдвигаем r
     * влево; при точном равенстве сразу возвращаем target. Каждый шаг обновляем
     * лучшую сумму.
     *
     * Время O(n^2), дополнительная память O(1).
     */
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int best = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < n - 2; i++) {
            int l = i + 1, r = n - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == target) return target;
                if (Math.abs(sum - target) < Math.abs(best - target)) best = sum;
                if (sum < target) l++;
                else r--;
            }
        }
        return best;
    }
}
