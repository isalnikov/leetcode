/**
 * LeetCode 349 — Intersection of Two Arrays (Easy).
 * https://leetcode.com/problems/intersection-of-two-arrays/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class IntersectionOfTwoArrays {

    /**
     * Задача: уникальные элементы, встречающиеся в обоих массивах.
     *
     * Инсайт: HashSet(nums1) + LinkedHashSet для результата.
     *
     * Время O(n+m), память O(n+m).
     */
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) set1.add(num);
        Set<Integer> res = new LinkedHashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) res.add(num);
        }
        int[] ans = new int[res.size()];
        int i = 0;
        for (int num : res) ans[i++] = num;
        return ans;
    }
}
