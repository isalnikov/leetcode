/**
 * LeetCode 373 — Find K Pairs with Smallest Sums (Medium).
 * https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
 * Accepted (Java). Arbiter: оба корректны; выбран кандидат B (Long-компаратор + короткий массив как строки).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class FindKPairsWithSmallestSums {

    /**
     * Задача: k пар (u,v) с наименьшими суммами (массивы отсортированы).
     *
     * Инсайт (k-way merge): куча по сумме; строки = короткий массив;
     * из каждой пары продвигаем столбцовый индекс.
     *
     * Время O(k log min(n,m,k)), память O(min(n,m,k)).
     */
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        int n = nums1.length, m = nums2.length;
        if (n == 0 || m == 0 || k <= 0) return new ArrayList<>();
        boolean swapped = n > m;
        int[] a = swapped ? nums2 : nums1;
        int[] b = swapped ? nums1 : nums2;
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) ->
            Long.compare((long) a[x[0]] + b[x[1]], (long) a[y[0]] + b[y[1]]));
        int rows = Math.min(a.length, k);
        for (int i = 0; i < rows; i++) pq.offer(new int[]{i, 0});
        List<List<Integer>> res = new ArrayList<>();
        while (!pq.isEmpty() && res.size() < k) {
            int[] p = pq.poll();
            int i = p[0], j = p[1];
            res.add(swapped ? Arrays.asList(b[j], a[i]) : Arrays.asList(a[i], b[j]));
            if (j + 1 < b.length) pq.offer(new int[]{i, j + 1});
        }
        return res;
    }
}
