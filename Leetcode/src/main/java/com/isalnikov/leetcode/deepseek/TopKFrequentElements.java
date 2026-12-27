/**
 * LeetCode 347 — Top K Frequent Elements (Medium).
 * https://leetcode.com/problems/top-k-frequent-elements/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {

    /**
     * Задача: k самых частых элементов (любом порядке).
     *
     * Инсайт (bucket sort): корзины по частоте (индекс=частота), обход с конца.
     *
     * Время O(n), память O(n).
     */
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) freq.merge(num, 1, Integer::sum);
        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int c = e.getValue();
            if (buckets[c] == null) buckets[c] = new ArrayList<>();
            buckets[c].add(e.getKey());
        }
        int[] res = new int[k];
        int idx = 0;
        for (int c = buckets.length - 1; c >= 1 && idx < k; c--) {
            if (buckets[c] == null) continue;
            for (int num : buckets[c]) {
                res[idx++] = num;
                if (idx == k) break;
            }
        }
        return res;
    }
}
