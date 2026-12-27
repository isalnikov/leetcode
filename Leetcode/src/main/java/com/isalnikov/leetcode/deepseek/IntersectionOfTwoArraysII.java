/**
 * LeetCode 350 — Intersection of Two Arrays II (Easy).
 * https://leetcode.com/problems/intersection-of-two-arrays-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IntersectionOfTwoArraysII {

    /**
     * Задача: пересечение с сохранением дубликатов (мин. счётчиков).
     *
     * Инсайт: HashMap-счётчики по короткому массиву; вычитание по длинному.
     *
     * Время O(n+m), память O(min(n,m)).
     */
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] shorter = nums1.length <= nums2.length ? nums1 : nums2;
        int[] longer = nums1.length <= nums2.length ? nums2 : nums1;
        Map<Integer, Integer> counts = new HashMap<>();
        for (int x : shorter) counts.merge(x, 1, Integer::sum);
        List<Integer> result = new ArrayList<>();
        for (int x : longer) {
            int c = counts.getOrDefault(x, 0);
            if (c > 0) {
                result.add(x);
                if (c == 1) counts.remove(x);
                else counts.put(x, c - 1);
            }
        }
        int[] ans = new int[result.size()];
        for (int i = 0; i < ans.length; i++) ans[i] = result.get(i);
        return ans;
    }
}
