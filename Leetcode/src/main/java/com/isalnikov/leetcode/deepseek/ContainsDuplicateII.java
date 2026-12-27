/**
 * LeetCode 219 — Contains Duplicate II (Easy).
 * https://leetcode.com/problems/contains-duplicate-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicateII {

    /**
     * Задача: два разных индекса i,j с nums[i]==nums[j] и |i-j| <= k.
     *
     * Инсайт (скользящее окно HashSet): в множестве только последние k элементов;
     * add()==false → дубликат в радиусе k.
     *
     * Время O(n), память O(k).
     */
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!window.add(nums[i])) return true;
            if (window.size() > k) window.remove(nums[i - k]);
        }
        return false;
    }
}
