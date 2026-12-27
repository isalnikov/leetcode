/**
 * LeetCode 480 — Sliding Window Median (Hard).
 * https://leetcode.com/problems/sliding-window-median/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 2500 случайных тестов против brute-force — 0 расхождений; n=100000 — 186 мс.
 *
 * ЧТО: медиана каждого окна размера k (чётное — среднее двух центральных).
 *
 * ПОЧЕМУ: два TreeSet<int[]> с уникальным ключом {value, index}:
 *   low — нижняя половина (value DESC, first()=максимум), high — верхняя (ASC);
 *   инвариант |low|==|high| или |low|==|high|+1; медиана O(1) с вершин;
 *   индекс разводит дубликаты; чётная медиана — (long)low+high / 2.0.
 *
 * КАК: add → в low если val <= low.first() иначе high; remove → искать в low,
 * иначе в high; rebalance — перекидывать вершины до инварианта размеров.
 *
 * МИНИ-ПРИМЕР [1,3,-1,-3,5,3,6,7], k=3:
 *   окно [1,3,-1]: low={-1,1}, high={3} → 1.0;
 *   окно [3,-1,-3]: low={-3,-1}, high={3} → -1.0; и т.д. → [1,-1,-1,3,5,6].
 *
 * Время O(n log k), память O(k).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.TreeSet;

public class SlidingWindowMedian {

    /**
     * Задача: медиана каждого окна размера k (скользящее окно).
     */
    public double[] medianSlidingWindow(int[] nums, int k) {
        TreeSet<int[]> low = new TreeSet<>((a, b) ->
            a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(b[1], a[1]));
        TreeSet<int[]> high = new TreeSet<>((a, b) ->
            a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        double[] ans = new double[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            add(low, high, nums[i], i);

            if (i >= k - 1) {
                if (low.size() == high.size()) {
                    ans[i - k + 1] = ((long) low.first()[0] + (long) high.first()[0]) / 2.0;
                } else {
                    ans[i - k + 1] = low.first()[0];
                }

                int out = i - k + 1;
                remove(low, high, nums[out], out);
            }
        }

        return ans;
    }

    private void add(TreeSet<int[]> low, TreeSet<int[]> high, int val, int idx) {
        int[] e = {val, idx};
        if (low.isEmpty() || val <= low.first()[0]) {
            low.add(e);
        } else {
            high.add(e);
        }
        rebalance(low, high);
    }

    private void remove(TreeSet<int[]> low, TreeSet<int[]> high, int val, int idx) {
        int[] e = {val, idx};
        if (low.contains(e)) {
            low.remove(e);
        } else {
            high.remove(e);
        }
        rebalance(low, high);
    }

    private void rebalance(TreeSet<int[]> low, TreeSet<int[]> high) {
        while (low.size() > high.size() + 1) {
            high.add(low.pollFirst());
        }
        while (low.size() < high.size()) {
            low.add(high.pollFirst());
        }
        if (!low.isEmpty() && !high.isEmpty() && low.first()[0] > high.first()[0]) {
            int[] a = low.pollFirst();
            int[] b = high.pollFirst();
            low.add(b);
            high.add(a);
        }
    }
}
